package com.manekelsa.app.data.repository

import com.google.firebase.firestore.FirebaseFirestore
import com.manekelsa.app.data.Result
import com.manekelsa.app.data.model.User
import kotlinx.coroutines.tasks.await
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class UserRepository @Inject constructor(
    private val firestore: FirebaseFirestore
) {
    private val usersCollection = firestore.collection("users")

    suspend fun getUser(userId: String): Result<User> {
        return try {
            val document = usersCollection.document(userId).get().await()
            val user = document.toObject(User::class.java)
            if (user != null) {
                Result.Success(user)
            } else {
                Result.Error(Exception("User not found"))
            }
        } catch (e: Exception) {
            Result.Error(e)
        }
    }

    suspend fun saveUser(user: User): Result<Boolean> {
        return try {
            usersCollection.document(user.id).set(user).await()
            Result.Success(true)
        } catch (e: Exception) {
            Result.Error(e)
        }
    }
}
