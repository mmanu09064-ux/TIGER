package com.example.ui.viewmodel

import android.app.Application
import android.util.Log
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.database.EventDatabase
import com.example.data.models.EventBooking
import com.example.data.models.CustomerReview
import com.example.data.repository.EventRepository
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

class TigerEventsViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: EventRepository

    val allBookings: StateFlow<List<EventBooking>>
    val allReviews: StateFlow<List<CustomerReview>>

    // Booking form / Calculator states
    var calcCustomerName = MutableStateFlow("")
    var calcCustomerPhone = MutableStateFlow("")
    var calcLocation = MutableStateFlow("")
    var calcEventType = MutableStateFlow("Marriage")
    var calcEventDate = MutableStateFlow("")
    var calcSelectedDecors = MutableStateFlow(setOf<String>())
    var calcDurationHours = MutableStateFlow(12)
    var calcExtensionHours = MutableStateFlow(0)
    var calcVehicleProvidedByCustomer = MutableStateFlow(false)
    var calcVehicleWaitingHours = MutableStateFlow(0)
    var calcMakeupOption = MutableStateFlow("None")

    // Dynamic quote results
    val calculatedLabor = calcSelectedDecors.map { d ->
        val catCount = d.size
        // Base is 3000, 1500 per additional decoration category
        if (catCount <= 1) 3000.0 else 3000.0 + (catCount - 1) * 1500.0
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), 3000.0)

    val calculatedExtension = calcExtensionHours.map { hr ->
        hr * 500.0 // strictly 500 Rupees extra per hour
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), 0.0)

    val calculatedVehicleWaiting = calcVehicleWaitingHours.map { hr ->
        hr * 200.0 // strictly 200 Rupees per hour waiting charge
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), 0.0)

    val calculatedMakeup = calcMakeupOption.map { option ->
        val service = com.example.ui.utils.EventData.makeupServices.find { it.name == option }
        service?.tigerPrice ?: 0.0
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), 0.0)

    val calculatedTotal = combine(
        calculatedLabor,
        calculatedExtension,
        calculatedVehicleWaiting,
        calculatedMakeup,
        calcVehicleProvidedByCustomer
    ) { labor, ext, wait, makeup, customerVehicle ->
        val baseFreight = if (!customerVehicle) 1500.0 else 0.0
        labor + ext + wait + makeup + baseFreight
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), 3000.0)

    // Scanner / Search states
    var searchQuoteQuery = MutableStateFlow("")
    var scannedCodeResult = MutableStateFlow<EventBooking?>(null)

    // Active Gallery Filter
    var selectedCategoryFilter = MutableStateFlow("All")

    init {
        val database = EventDatabase.getDatabase(application)
        repository = EventRepository(database.eventDao())

        allBookings = repository.allBookings
            .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

        allReviews = repository.allReviews
            .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

        // Auto prepopulate
        viewModelScope.launch {
            try {
                repository.prepopulateReviewsIfEmpty()
            } catch (e: Exception) {
                Log.e("TigerEventsViewModel", "Failed to prepopulate: ${e.message}")
            }
        }
    }

    // Perform Booking submission & return success result
    fun submitBooking(onSuccess: (EventBooking) -> Unit, onError: (String) -> Unit) {
        val name = calcCustomerName.value.trim()
        val phone = calcCustomerPhone.value.trim()
        val loc = calcLocation.value.trim()
        val date = calcEventDate.value.trim()

        if (name.isEmpty() || phone.isEmpty() || loc.isEmpty() || date.isEmpty()) {
            onError("Please fill in Name, Phone, Location and Date.")
            return
        }

        if (calcSelectedDecors.value.isEmpty() && calcMakeupOption.value == "None") {
            onError("Please select at least one decoration decor or a makeup styling option.")
            return
        }

        viewModelScope.launch {
            val finalBooking = EventBooking(
                customerName = name,
                customerPhone = phone,
                eventType = calcEventType.value,
                eventDate = date,
                location = loc,
                durationHours = calcDurationHours.value,
                extensionHours = calcExtensionHours.value,
                vehicleProvidedByCustomer = calcVehicleProvidedByCustomer.value,
                vehicleWaitingHours = calcVehicleWaitingHours.value,
                makeupOption = calcMakeupOption.value,
                selectedDecors = calcSelectedDecors.value.joinToString(", "),
                laborCharge = calculatedLabor.value,
                extensionCharge = calculatedExtension.value,
                vehicleWaitingCharge = calculatedVehicleWaiting.value,
                makeupCharge = calculatedMakeup.value,
                totalQuoteAmount = calculatedTotal.value
            )

            try {
                val quoteId = repository.insertBooking(finalBooking)
                val insertedWithId = finalBooking.copy(id = quoteId.toInt())
                onSuccess(insertedWithId)
            } catch (e: Exception) {
                onError("Database error: ${e.localizedMessage}")
            }
        }
    }

    // Add Review
    fun submitReview(
        customerName: String,
        category: String,
        rating: Int,
        text: String,
        onSuccess: () -> Unit,
        onError: (String) -> Unit
    ) {
        if (customerName.trim().isEmpty() || text.trim().isEmpty()) {
            onError("Please fill in your name and review text.")
            return
        }

        viewModelScope.launch {
            val newReview = CustomerReview(
                customerName = customerName.trim(),
                eventCategory = category,
                rating = rating,
                reviewText = text.trim(),
                reviewDate = "Today"
            )
            try {
                repository.insertReview(newReview)
                onSuccess()
            } catch (e: Exception) {
                onError("Database error: ${e.localizedMessage}")
            }
        }
    }

    fun deleteBooking(id: Int) {
        viewModelScope.launch {
            repository.deleteBooking(id)
        }
    }

    fun searchAndUpdateScannedQuote(query: String) {
        val trimmed = query.trim()
        if (trimmed.isEmpty()) {
            scannedCodeResult.value = null
            return
        }
        val bookingList = allBookings.value
        val found = bookingList.firstOrNull {
            it.customerPhone.contains(trimmed, ignoreCase = true) ||
            it.customerName.contains(trimmed, ignoreCase = true) ||
            "TIGER-${it.id}".equals(trimmed, ignoreCase = true) ||
            it.id.toString() == trimmed
        }
        scannedCodeResult.value = found
    }

    // Reset Calculator Form
    fun clearForm() {
        calcCustomerName.value = ""
        calcCustomerPhone.value = ""
        calcLocation.value = ""
        calcEventType.value = "Marriage"
        calcEventDate.value = ""
        calcSelectedDecors.value = emptySet()
        calcDurationHours.value = 12
        calcExtensionHours.value = 0
        calcVehicleProvidedByCustomer.value = false
        calcVehicleWaitingHours.value = 0
        calcMakeupOption.value = "None"
        scannedCodeResult.value = null
    }
}
