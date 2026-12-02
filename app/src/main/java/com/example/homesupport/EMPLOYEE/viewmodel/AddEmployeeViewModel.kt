package com.example.homesupport.EMPLOYEE.viewmodel

import android.util.Log
import android.util.Patterns
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.homesupport.EMPLOYEE.dto.EmployeeSignUpRequest
import com.example.homesupport.EMPLOYEE.dto.EmployeeSignUpResponse
import com.example.homesupport.EMPLOYEE.repository.EmployeeSignUpRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import jakarta.inject.Inject
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.launch
import java.io.IOException

// Har field ka inline error (null = error nahi hai)
data class AddEmployeeFormErrors(
    val phone: String? = null,
    val name: String? = null,
    val email: String? = null,
    val role: String? = null,
    val aadhaar: String? = null,
    val address: String? = null,
    val accountType: String? = null
) {
    fun hasNoErrors(): Boolean =
        listOf(phone, name, email, role, aadhaar, address, accountType).all { it == null }
}

@HiltViewModel
class AddEmployeeViewModel @Inject constructor(
    private val repository: EmployeeSignUpRepository
) : ViewModel() {

    // ===================== DROPDOWN OPTIONS =====================
    // TODO: ye values backend jo exactly accept karta hai unse match kar (spelling/case dono)
    val roleOptions = listOf("Warden", "Maintenance Staff", "Helper", "Cleaner")
    val accountTypeOptions = listOf("Authority", "Partner")

    // ===================== FORM STATE =====================
    var phoneNumber by mutableStateOf("")
        private set

    var name by mutableStateOf("")
        private set

    var email by mutableStateOf("")
        private set

    var role by mutableStateOf("")
        private set

    var aadhaarNumber by mutableStateOf("")
        private set

    var address by mutableStateOf("")
        private set

    var accountType by mutableStateOf("")
        private set

    var formErrors by mutableStateOf(AddEmployeeFormErrors())
        private set

    // ===================== API STATE =====================
    var isLoading by mutableStateOf(false)
        private set

    var errorMessage by mutableStateOf<String?>(null)
        private set

    // Success screen isi se emp_id aur password dikhati hai
    var signUpResponse by mutableStateOf<EmployeeSignUpResponse?>(null)
        private set

    // One-shot flag: Add screen isko dekh ke success screen pe navigate karti hai,
    // phir onSuccessNavigated() se false kar deti hai (back aane par dobara navigate na ho)
    var navigateToSuccess by mutableStateOf(false)
        private set

    // ===================== UPDATE FUNCTIONS =====================
    // Type karte hi us field ka error hat jata hai

    fun updatePhoneNumber(value: String) {
        // Sirf digits, max 10 (TODO: backend +91 ke saath chahta hai to yaha change kar)
        phoneNumber = value.filter { it.isDigit() }.take(10)
        formErrors = formErrors.copy(phone = null)
    }

    fun updateName(value: String) {
        name = value
        formErrors = formErrors.copy(name = null)
    }

    fun updateEmail(value: String) {
        email = value.trim()
        formErrors = formErrors.copy(email = null)
    }

    fun updateRole(value: String) {
        role = value
        formErrors = formErrors.copy(role = null)
    }

    fun updateAadhaarNumber(value: String) {
        // Aadhaar 12 digit ka hota hai
        aadhaarNumber = value.filter { it.isDigit() }.take(12)
        formErrors = formErrors.copy(aadhaar = null)
    }

    fun updateAddress(value: String) {
        address = value
        formErrors = formErrors.copy(address = null)
    }

    fun updateAccountType(value: String) {
        accountType = value
        formErrors = formErrors.copy(accountType = null)
    }

    fun clearError() {
        errorMessage = null
    }

    fun onSuccessNavigated() {
        navigateToSuccess = false
    }

    // Done / back dabane par call hota hai -> form + password dono memory se saaf
    fun clearState() {
        phoneNumber = ""
        name = ""
        email = ""
        role = ""
        aadhaarNumber = ""
        address = ""
        accountType = ""
        formErrors = AddEmployeeFormErrors()
        errorMessage = null
        signUpResponse = null
        navigateToSuccess = false
    }

    // ===================== VALIDATION =====================
    private fun validateForm(): Boolean {
        val errors = AddEmployeeFormErrors(
            phone = when {
                phoneNumber.isBlank() -> "Phone number is required"
                phoneNumber.length != 10 -> "Enter a valid 10 digit phone number"
                else -> null
            },
            name = if (name.isBlank()) "Name is required" else null,
            email = when {
                email.isBlank() -> "Email is required"
                !Patterns.EMAIL_ADDRESS.matcher(email).matches() -> "Enter a valid email address"
                else -> null
            },
            role = if (role.isBlank()) "Please select a role" else null,
            aadhaar = when {
                aadhaarNumber.isBlank() -> "Aadhaar number is required"
                aadhaarNumber.length != 12 -> "Aadhaar number must be 12 digits"
                else -> null
            },
            address = if (address.isBlank()) "Address is required" else null,
            accountType = if (accountType.isBlank()) "Please select an account type" else null
        )
        formErrors = errors
        return errors.hasNoErrors()
    }

    // ===================== API CALL =====================
    fun addEmployee() {
        if (isLoading) return // double tap se duplicate employee na bane
        errorMessage = null

        if (!validateForm()) return

        viewModelScope.launch {
            isLoading = true
            try {
                val request = EmployeeSignUpRequest(
                    phone_number =  phoneNumber.trim(),
                    name = name.trim(),
                    email = email.trim(),
                    role = role,
                    aadhaar_number = aadhaarNumber,
                    address = address.trim(),
                    account_type = accountType
                )

                val response = repository.addEmployee(request)

                if (response.isSuccessful) {
                    val body = response.body()
                    if (body?.emp_id.isNullOrBlank() || body?.password.isNullOrBlank()) {
                        // Password dobara nahi milta, isliye ye case alag se bata rahe hai
                        errorMessage = "Employee was created but credentials were not received from server."
                    } else {
                        signUpResponse = body
                        navigateToSuccess = true
                    }
                } else {
                    Log.d("ADD_EMPLOYEE_API", "request=$request")
                    Log.e("ADD_EMPLOYEE_API", "code=${response.code()} errorBody=${response.errorBody()?.string()}")
                    when (response.code()) {
                        400 -> errorMessage = "Invalid employee details"
                        401 -> errorMessage = "Session Expired. Please login again."
                        403 -> errorMessage = "You are not authorized to add employees."
                        404 -> errorMessage = "Resource Not Found"
                        409 -> errorMessage = "Employee already exists with these details."
                        500 -> errorMessage = "Server Error. Please try again."
                        else -> errorMessage = "Something Went Wrong."
                    }
                }
            } catch (e: CancellationException) {
                throw e // coroutine cancel ko swallow nahi karna
            } catch (e: IOException) {
                Log.e("ADD_EMPLOYEE_API", "Network error", e)
                errorMessage = "Network error. Please check your connection."
            } catch (e: Exception) {
                Log.e("ADD_EMPLOYEE_API", "Error", e)
                errorMessage = e.message ?: "Unknown Error"
            } finally {
                isLoading = false
            }
        }
    }
}