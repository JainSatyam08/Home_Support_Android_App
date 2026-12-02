package com.example.homesupport.EMPLOYEE.dto



data class EmployeeSignUpRequest (
    val phone_number: String,
    val name: String,
    val email: String,
    val role: String,
    val aadhaar_number: String,
    val address: String,
    val account_type: String
)