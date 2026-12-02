package com.example.homesupport.EMPLOYEE.repository

import android.util.Log
import com.example.homesupport.EMPLOYEE.dto.AllEmployeeDTO
import com.example.homesupport.EMPLOYEE.dto.DashBoardDTOs.DashBoardRecentServiceResponse
import com.example.homesupport.EMPLOYEE.network.EmployeeAuthApi
import com.example.homesupport.dto.AllServiceResponse
import com.example.homesupport.network.AuthApi
import javax.inject.Inject

class AllEmployeeRepository @Inject constructor(
    private val employeeAuthApi: EmployeeAuthApi
) {
    suspend fun getAllEmployee(): List<AllEmployeeDTO> {

        val response = employeeAuthApi.getAllEmployee()

        Log.d("ALL_EMPLOYEE_API", "HTTP Code = ${response.code()}")
        Log.d("ALL_EMPLOYEE_API", "Is Successful = ${response.isSuccessful}")

        if (!response.isSuccessful) {
            val error = response.errorBody()?.string()
            Log.e("ALL_EMPLOYEE_API", "Error Body = $error")

            throw Exception("All Employee API failed: ${response.code()}")
        }

        val body = response.body()

        Log.d("ALL_EMPLOYEE_API", "Response Body = $body")

        if (!response.isSuccessful) {
            throw Exception("All Employee API failed: ${response.code()}")
        }

        return response.body()
            ?: throw Exception("All Employee response is empty")
    }
}