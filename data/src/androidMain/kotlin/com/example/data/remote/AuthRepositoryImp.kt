package com.example.data.remote

import com.example.domain.repository.AuthRepository
import com.example.model.state.ApiResult
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.GoogleAuthProvider
import kotlinx.coroutines.tasks.await

class AuthRepositoryImp(
    private val firebaseAuth: FirebaseAuth
) : AuthRepository {
    override suspend fun login(
        email: String,
        password: String
    ): ApiResult<Unit> =
        try {
            firebaseAuth.signInWithEmailAndPassword(email, password).await()
            ApiResult.Success(Unit)
        } catch (e: Exception) {
            ApiResult.Error(e.message ?: "An error occurred")
        }

    override suspend fun register(
        email: String,
        password: String
    ): ApiResult<String> =
        try {
            val authResult = firebaseAuth.createUserWithEmailAndPassword(email, password).await()
            val uid = authResult.user?.uid ?: return ApiResult.Error("error registering user")
            ApiResult.Success(uid)
        } catch (e: Exception) {
            ApiResult.Error(e.message ?: "error registering user")
        }

    override suspend fun forgetPassword(email: String): ApiResult<Unit> =
        try {
            firebaseAuth.sendPasswordResetEmail(email).await()
            ApiResult.Success(Unit)
        } catch (e: Exception) {
            ApiResult.Error(e.message ?: "An error occurred")
        }

    override suspend fun signInWithGoogle(idToken: String): ApiResult<Unit> =
        try {
            val credential = GoogleAuthProvider.getCredential(idToken, null)
            firebaseAuth.signInWithCredential(credential).await()
            ApiResult.Success(Unit)
        } catch (e: Exception) {
            ApiResult.Error(e.message ?: "An error occurred")
        }

    override fun getCurrentUserId(): String? = firebaseAuth.uid ?: firebaseAuth.currentUser?.uid

    override suspend fun logout(): ApiResult<Unit> =
        try {
            firebaseAuth.signOut()
            ApiResult.Success(Unit)
        } catch (e: Exception) {
            ApiResult.Error(e.message ?: "An error occurred")
        }
}
