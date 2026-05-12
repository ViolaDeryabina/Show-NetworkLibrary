package com.example.networklibrary

import android.graphics.BitmapFactory
import com.example.networklibrary.data.dataSources.NetworkResult
import com.example.networklibrary.data.dto.UpdateProfileRequest
import com.example.networklibrary.data.repositoryImpl.FilesRepositoryImpl
import com.example.networklibrary.data.repositoryImpl.UserRepositoryImpl
import dagger.hilt.android.testing.HiltAndroidTest
import dagger.hilt.android.testing.HiltTestApplication
import junit.framework.TestCase.assertEquals
import junit.framework.TestCase.assertTrue
import kotlinx.coroutines.test.runTest
import org.junit.Test
import org.robolectric.annotation.Config
import javax.inject.Inject

@HiltAndroidTest
@Config(application = HiltTestApplication::class)
class FileUnitTest: BaseNetworkTest() {

    @Inject
    lateinit var fileRepository: FilesRepositoryImpl

    @Inject
    lateinit var userRepository: UserRepositoryImpl

    @Test
    fun fileGetPhotoUnitTest() = runTest {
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


        val resultGetPhoto = fileRepository.getPhoto(dataAuth.record.id,dataGetProfile.photo)
        assertTrue(resultGetProfile is NetworkResult.Success)

//        val responseBody = (resultGetPhoto as NetworkResult.Success).data
//        val inputStream = responseBody.byteStream()
//        val bitmap = BitmapFactory.decodeStream(inputStream)


    }
}