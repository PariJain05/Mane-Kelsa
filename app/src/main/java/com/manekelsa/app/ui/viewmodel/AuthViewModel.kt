package com.manekelsa.app.ui.viewmodel

import android.app.Activity
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.google.firebase.FirebaseException
import com.google.firebase.auth.PhoneAuthCredential
import com.google.firebase.auth.PhoneAuthOptions
import com.google.firebase.auth.PhoneAuthProvider
import com.google.firebase.auth.FirebaseAuth
import com.manekelsa.app.data.Result
import com.manekelsa.app.data.model.User
import com.manekelsa.app.data.repository.AuthRepository
import com.manekelsa.app.data.repository.UserRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import java.util.concurrent.TimeUnit
import javax.inject.Inject

@HiltViewModel
class AuthViewModel @Inject constructor(
    private val authRepository: AuthRepository,
    private val userRepository: UserRepository,
    private val firebaseAuth: FirebaseAuth
) : ViewModel() {

    private val _authState = MutableStateFlow<Result<Boolean>>(Result.Loading)
    val authState: StateFlow<Result<Boolean>> = _authState

    private val _currentUser = MutableStateFlow<User?>(null)
    val currentUser: StateFlow<User?> = _currentUser

    private val _otpSent = MutableStateFlow(false)
    val otpSent: StateFlow<Boolean> = _otpSent

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading
    
    private val _errorMessage = MutableStateFlow<String?>(null)
    val errorMessage: StateFlow<String?> = _errorMessage

    private var storedVerificationId: String? = null
    private var resendToken: PhoneAuthProvider.ForceResendingToken? = null

    fun checkAuthStatus() {
        val user = authRepository.currentUser
        if (user != null) {
            _authState.value = Result.Success(true)
            fetchUserProfile(user.uid)
        } else {
            _authState.value = Result.Success(false)
        }
    }

    private fun fetchUserProfile(uid: String) {
        viewModelScope.launch {
            when (val result = userRepository.getUser(uid)) {
                is Result.Success -> _currentUser.value = result.data
                is Result.Error -> _currentUser.value = null // Not registered fully
                else -> {}
            }
        }
    }

    fun sendOtp(phoneNumber: String, activity: Activity) {
        _isLoading.value = true
        _errorMessage.value = null
        
        val callbacks = object : PhoneAuthProvider.OnVerificationStateChangedCallbacks() {
            override fun onVerificationCompleted(credential: PhoneAuthCredential) {
                signInWithPhoneAuthCredential(credential)
            }

            override fun onVerificationFailed(e: FirebaseException) {
                _isLoading.value = false
                _errorMessage.value = e.localizedMessage
            }

            override fun onCodeSent(
                verificationId: String,
                token: PhoneAuthProvider.ForceResendingToken
            ) {
                _isLoading.value = false
                _otpSent.value = true
                storedVerificationId = verificationId
                resendToken = token
            }
        }

        val formattedPhone = if (phoneNumber.startsWith("+")) phoneNumber else "+91$phoneNumber"

        val options = PhoneAuthOptions.newBuilder(firebaseAuth)
            .setPhoneNumber(formattedPhone)
            .setTimeout(60L, TimeUnit.SECONDS)
            .setActivity(activity)
            .setCallbacks(callbacks)
            .build()
            
        PhoneAuthProvider.verifyPhoneNumber(options)
    }

    fun verifyOtp(code: String) {
        val verificationId = storedVerificationId ?: return
        _isLoading.value = true
        _errorMessage.value = null
        val credential = PhoneAuthProvider.getCredential(verificationId, code)
        signInWithPhoneAuthCredential(credential)
    }

    private fun signInWithPhoneAuthCredential(credential: PhoneAuthCredential) {
        viewModelScope.launch {
            when (val result = authRepository.signInWithCredential(credential)) {
                is Result.Success -> {
                    _isLoading.value = false
                    _authState.value = Result.Success(true)
                }
                is Result.Error -> {
                    _isLoading.value = false
                    _errorMessage.value = result.exception.localizedMessage
                }
                else -> {}
            }
        }
    }

    fun saveUserProfile(user: User) {
        viewModelScope.launch {
            userRepository.saveUser(user)
            _currentUser.value = user
        }
    }
    
    fun signOut() {
        authRepository.signOut()
        _currentUser.value = null
        _authState.value = Result.Success(false)
    }

    fun devLogin() {
        _isLoading.value = true
        _errorMessage.value = null
        viewModelScope.launch {
            when (val result = authRepository.signInAnonymously()) {
                is Result.Success -> {
                    _isLoading.value = false
                    _authState.value = Result.Success(true)
                }
                is Result.Error -> {
                    _isLoading.value = false
                    _errorMessage.value = result.exception.localizedMessage
                }
                else -> {}
            }
        }
    }
}
