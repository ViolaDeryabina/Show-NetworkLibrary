package com.example.networklibrary

import com.example.networklibrary.data.dataSources.NetworkResult
import com.example.networklibrary.data.dto.AuthRequest
import com.example.networklibrary.data.dto.RegisterRequest
import com.example.networklibrary.data.repositoryImpl.AuthRepositoryImpl
import dagger.hilt.android.testing.HiltAndroidRule
import dagger.hilt.android.testing.HiltAndroidTest
import dagger.hilt.android.testing.HiltTestApplication
import junit.framework.TestCase.assertEquals
import junit.framework.TestCase.assertTrue
import kotlinx.coroutines.test.runTest
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config
import javax.inject.Inject

@HiltAndroidTest
@Config(application = HiltTestApplication::class)
class AuthUnitTest: BaseNetworkTest() {
    @Test
    fun authUnitPositiveTest() = runTest {
        val (email, dataAuth) = createAndAuthUser()

        assertEquals(email, dataAuth.record.email)
        assertEquals("Violetta", dataAuth.record.firstName)
    }
}