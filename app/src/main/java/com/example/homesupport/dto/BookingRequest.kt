package com.example.homesupport.dto

data class BookingRequest(
    val serviceType: String,
    val problemType: String?,
    val problemDesc: String?,
    val preferredDate: String,
    val preferredSlot: String,
    val hostel:String,
    val room:String,
    val block: String
)
