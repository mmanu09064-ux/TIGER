package com.example.data.repository

import com.example.data.dao.EventDao
import com.example.data.models.EventBooking
import com.example.data.models.CustomerReview
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first

class EventRepository(private val eventDao: EventDao) {

    val allBookings: Flow<List<EventBooking>> = eventDao.getAllBookings()
    val allReviews: Flow<List<CustomerReview>> = eventDao.getAllReviews()

    suspend fun insertBooking(booking: EventBooking): Long {
        return eventDao.insertBooking(booking)
    }

    suspend fun deleteBooking(id: Int) {
        eventDao.deleteBookingById(id)
    }

    suspend fun insertReview(review: CustomerReview): Long {
        return eventDao.insertReview(review)
    }

    suspend fun deleteReview(id: Int) {
        eventDao.deleteReviewById(id)
    }

    suspend fun prepopulateReviewsIfEmpty() {
        val currentReviews = eventDao.getAllReviews().first()
        if (currentReviews.isEmpty()) {
            val defaultReviews = listOf(
                CustomerReview(
                    customerName = "Rajesh Kumar (Malleswaram)",
                    eventCategory = "Floral Decorations",
                    rating = 5,
                    reviewText = "Tiger Event Management created the most stunning traditional marigold and rose floral backdrop for our marriage. Their labor charges are genuine, and they completed everything 2 hours in advance!",
                    reviewDate = "15 Jan 2026",
                    isFeatured = true
                ),
                CustomerReview(
                    customerName = "Dr. Priya Sarin (JP Nagar)",
                    eventCategory = "Bridal Makeup & Styling",
                    rating = 5,
                    reviewText = "I booked their South Indian bridal hair grooming and saree draping. The stylist styled the jasmine drapes and temple jewelry on my braid perfectly. Excellent Bangalore rate comparison too!",
                    reviewDate = "22 Feb 2026",
                    isFeatured = true
                ),
                CustomerReview(
                    customerName = "Karthik Gowda (Whitefield)",
                    eventCategory = "Stage Setup & Lights",
                    rating = 4,
                    reviewText = "Very elegant stage drapes and LED background drapes. Punctual loading. The freight vehicle waiting charge was strictly 200/hr as quoted. Transparent pricing and helpful workforce.",
                    reviewDate = "12 Feb 2026",
                    isFeatured = true
                ),
                CustomerReview(
                    customerName = "Preeti Hegde (Yelahanka)",
                    eventCategory = "Theme Decorations",
                    rating = 5,
                    reviewText = "Booked Varalakshmi vratham flower decoration and Ganesha custom mandap. The layout with banana leaves and drapes was exceptionally traditional. Very highly recommended!",
                    reviewDate = "05 Mar 2026",
                    isFeatured = false
                ),
                CustomerReview(
                    customerName = "Sandeep & Neha (Koramangala)",
                    eventCategory = "Balloon Decorations",
                    rating = 4,
                    reviewText = "Fantastic birthday balloon arch and cake table centerpieces. Creative and responsive coordination on WhatsApp. Will book again!",
                    reviewDate = "10 Mar 2026",
                    isFeatured = false
                )
            )
            for (review in defaultReviews) {
                eventDao.insertReview(review)
            }
        }
    }
}
