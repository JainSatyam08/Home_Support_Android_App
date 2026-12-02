package com.example.homesupport.EMPLOYEE.components.dashboardscreen.data

data class Complaint(
    val id: String,
    val title: String,
    val location: String,
    val category: ComplaintCategory,
    val timeAgo: String
)

