package com.example.data.models

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "event_bookings")
data class EventBooking(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val customerName: String,
    val customerPhone: String,
    val eventType: String,
    val eventDate: String,
    val location: String,
    val durationHours: Int,
    val extensionHours: Int = 0,
    val vehicleProvidedByCustomer: Boolean = false,
    val vehicleWaitingHours: Int = 0,
    val makeupOption: String = "None",
    val selectedDecors: String, // Comma-separated list of categories
    val laborCharge: Double = 3000.0,
    val extensionCharge: Double = 0.0,
    val vehicleWaitingCharge: Double = 0.0,
    val makeupCharge: Double = 0.0,
    val totalQuoteAmount: Double,
    val timestamp: Long = System.currentTimeMillis()
)

@Entity(tableName = "customer_reviews")
data class CustomerReview(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val customerName: String,
    val eventCategory: String,
    val rating: Int,
    val reviewText: String,
    val reviewDate: String,
    val customerPhotoUrl: String = "",
    val isFeatured: Boolean = false,
    val timestamp: Long = System.currentTimeMillis()
)
