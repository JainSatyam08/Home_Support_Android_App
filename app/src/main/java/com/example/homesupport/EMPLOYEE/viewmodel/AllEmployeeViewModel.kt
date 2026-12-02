package com.example.homesupport.EMPLOYEE.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.homesupport.EMPLOYEE.dto.AllEmployeeDTO
import com.example.homesupport.EMPLOYEE.repository.AllEmployeeRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import jakarta.inject.Inject
import kotlinx.coroutines.launch

@HiltViewModel
class AllEmployeeViewModel @Inject constructor(
    private val allEmployeeRepository: AllEmployeeRepository
): ViewModel(){
    var allEmployee by mutableStateOf<List<AllEmployeeDTO>>(emptyList())
        private set;
    var errorMessage by mutableStateOf<String?>(null)
        private set
    var isLoading by mutableStateOf(false)
        private set
    fun getAllEmployee(){
        viewModelScope.launch {
            isLoading = true
            errorMessage=null
            try {
                val response = allEmployeeRepository.getAllEmployee()
                allEmployee = response
            }
            catch (e: Exception) {

                errorMessage = e.message ?: "Something went wrong"

            } finally {

                isLoading = false

            }
        }
    }
}