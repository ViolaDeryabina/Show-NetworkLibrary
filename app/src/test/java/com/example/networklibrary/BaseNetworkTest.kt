package com.example.networklibrary

import com.example.networklibrary.data.dataSources.NetworkResult
import com.example.networklibrary.data.dto.AuthRequest
import com.example.networklibrary.data.dto.AuthResponse
import com.example.networklibrary.data.dto.RegisterRequest
import com.example.networklibrary.data.repositoryImpl.AuthRepositoryImpl
import dagger.hilt.android.testing.HiltAndroidRule
import dagger.hilt.android.testing.HiltAndroidTest
import dagger.hilt.android.testing.HiltTestApplication
import junit.framework.TestCase.assertEquals
import junit.framework.TestCase.assertTrue
import org.junit.Before
import org.junit.Rule
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config
import javax.inject.Inject

@HiltAndroidTest
@Config(application = HiltTestApplication::class)
@RunWith(RobolectricTestRunner::class)
open class BaseNetworkTest {
    @get:Rule
    val hiltRule = HiltAndroidRule(this)

    @Inject
    lateinit var authRepository: AuthRepositoryImpl

    @Before
    fun start(){
        hiltRule.inject()
    }

    suspend fun createAndAuthUser(): Pair<String, AuthResponse>{
        val email = "test_${System.currentTimeMillis()}@gmail.com"

        val requestRegister = RegisterRequest(
            email = email,
            password = "123456789",
            passwordConfirm = "123456789",
            firstName = "Violetta"
        )

        val result = authRepository.register(requestRegister)
        assertTrue(result is NetworkResult.Success)
        val data = (result as NetworkResult.Success).data

        assertEquals("Violetta", data.firstName)

        val requestAuth = AuthRequest(
            identity = email,
            password = "123456789"
        )
        val resultAuth = authRepository.auth(requestAuth)
        assertTrue(resultAuth is NetworkResult.Success)
        val dataAuth = (resultAuth as NetworkResult.Success).data

        assertEquals(email, dataAuth.record.email)
        assertEquals("Violetta", dataAuth.record.firstName)

        return email to (resultAuth as NetworkResult.Success).data
    }
}