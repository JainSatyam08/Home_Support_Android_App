package com.example.homesupport.EMPLOYEE.repository

import com.example.homesupport.EMPLOYEE.dto.EmployeeSignUpRequest
import com.example.homesupport.EMPLOYEE.dto.EmployeeSignUpResponse
import com.example.homesupport.EMPLOYEE.network.EmployeeAuthApi
import jakarta.inject.Inject
import retrofit2.Response

class EmployeeSignUpRepository @Inject constructor(
    private val employeeAuthApi: EmployeeAuthApi
){
    suspend fun addEmployee(request: EmployeeSignUpRequest): Response<EmployeeSignUpResponse> {
        return employeeAuthApi.signUp(request)
    }
}





