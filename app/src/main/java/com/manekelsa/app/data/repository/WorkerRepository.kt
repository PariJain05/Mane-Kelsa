package com.manekelsa.app.data.repository

import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.firestore.FirebaseFirestore
import com.manekelsa.app.data.Result
import com.manekelsa.app.data.model.Availability
import com.manekelsa.app.data.model.Role
import com.manekelsa.app.data.model.User
import kotlinx.coroutines.tasks.await
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class WorkerRepository @Inject constructor(
    private val firestore: FirebaseFirestore,
    private val realtimeDb: FirebaseDatabase
) {
    private val usersCollection = firestore.collection("users")
    private val availabilityRef = realtimeDb.getReference("availability")

    suspend fun getNearbyWorkers(): Result<List<User>> {
        return try {
            val snapshot = usersCollection.whereEqualTo("role", Role.WORKER.name).get().await()
            val workers = snapshot.documents.mapNotNull { it.toObject(User::class.java) }
            Result.Success(workers)
        } catch (e: Exception) {
            Result.Error(e)
        }
    }

    fun updateAvailability(availability: Availability) {
        availabilityRef.child(availability.userId).setValue(availability)
    }
}
