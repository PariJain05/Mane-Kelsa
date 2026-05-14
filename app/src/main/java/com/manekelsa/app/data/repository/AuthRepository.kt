package com.manekelsa.app.data.repository

import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.PhoneAuthCredential
import com.manekelsa.app.data.Result
import kotlinx.coroutines.tasks.await
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class AuthRepository @Inject constructor(
    private val auth: FirebaseAuth
) {
    val currentUser get() = auth.currentUser

    suspend fun signInWithCredential(credential: PhoneAuthCredential): Result<Boolean> {
        return try {
            auth.signInWithCredential(credential).await()
            Result.Success(true)
        } catch (e: Exception) {
            Result.Error(e)
        }
    }
    suspend fun signInAnonymously(): Result<Boolean> {
        return try {
            auth.signInAnonymously().await()
            Result.Success(true)
        } catch (e: Exception) {
            Result.Error(e)
        }
    }
    fun signOut() {
        auth.signOut()
    }
}
