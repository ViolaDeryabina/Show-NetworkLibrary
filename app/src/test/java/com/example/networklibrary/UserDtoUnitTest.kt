package com.example.networklibrary

import com.example.networklibrary.data.dataSources.NetworkResult
import com.example.networklibrary.data.dto.AuthRequest
import com.example.networklibrary.data.dto.RegisterRequest
import com.example.networklibrary.data.dto.UpdateProfileRequest
import com.example.networklibrary.data.repositoryImpl.AuthRepositoryImpl
import com.example.networklibrary.data.repositoryImpl.UserRepositoryImpl
import com.example.networklibrary.domain.repository.UserRepository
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
class UserDtoUnitTest: BaseNetworkTest() {
    @Inject
    lateinit var userRepository: UserRepositoryImpl

    @Test
    fun userGetProfileUnitTest() = runTest {
        val (email, dataAuth) = createAndAuthUser()

        assertEquals(email, dataAuth.record.email)
        assertEquals("Violetta", dataAuth.record.firstName)
        val resultGetProfile = userRepository.getProfile(dataAuth.token ,dataAuth.record.id)
        assertTrue(resultGetProfile is NetworkResult.Success)
        val dataGetProfile = (resultGetProfile as NetworkResult.Success).data

        assertEquals(email, dataGetProfile.email)
        assertEquals("Violetta", dataGetProfile.firstName)
        assertEquals(dataAuth.record.id, dataGetProfile.id)
    }

    @Test
    fun userUpdateProfileUnitTest() = runTest {
        val (email, dataAuth) = createAndAuthUser()

        assertEquals(email, dataAuth.record.email)
        assertEquals("Violetta", dataAuth.record.firstName)
        val request = UpdateProfileRequest(
            firstName = "Иван",
            lastName = "Иванов",
            address = "123",
            photo = null
        )
        val resultGetProfile = userRepository.updateProfile(dataAuth.token ,request,dataAuth.record.id)
        assertTrue(resultGetProfile is NetworkResult.Success)
        val dataGetProfile = (resultGetProfile as NetworkResult.Success).data

        assertEquals(email, dataGetProfile.email)
        assertEquals("Иван", dataGetProfile.firstName)
        assertEquals("Иванов", dataGetProfile.lastName)
        assertEquals("123", dataGetProfile.address)
        assertEquals(dataAuth.record.id, dataGetProfile.id)
    }
}