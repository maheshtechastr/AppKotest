package com.mpg.appkotest

import com.mpg.appkotest.sample.model.UserModelItem
import com.mpg.appkotest.sample.model.dummyData1
import com.mpg.appkotest.sample.MainViewModel
import com.mpg.appkotest.sample.UiState
import com.mpg.appkotest.sample.UserApi
import com.mpg.appkotest.sample.UserRepository
import com.mpg.appkotest.sample.UserService
import io.kotest.core.spec.style.FunSpec
import io.kotest.matchers.shouldBe
import io.mockk.coEvery
import io.mockk.mockk
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.take
import kotlinx.coroutines.flow.toList
import kotlinx.coroutines.launch
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain

@OptIn(ExperimentalCoroutinesApi::class)
class MainViewModelTest : FunSpec({

    val testDispatcher = StandardTestDispatcher()
    beforeTest {
        Dispatchers.setMain(testDispatcher)
    }

    afterTest {
        Dispatchers.resetMain()
    }

    test("should emit Success UiState when userRepository returns data") {
        runTest(testDispatcher) {
            // Arrange
            val mockApi = mockk<UserApi>()
            val mockUserList = dummyData1
            val mockService = mockk<UserService>()
            val repo = UserRepository(mockService)
            coEvery { mockApi.getUsers() } returns mockUserList
            coEvery { repo.getUserList() } returns mockUserList

            // Act
            val viewModel = MainViewModel(repo)

            val emitted = mutableListOf<UiState<List<UserModelItem>>>()

            val job = launch {
                viewModel.users
                    .take(2) // Loading + Success
                    .toList(emitted)
            } // If you accidentally use collect {} or forget take(n), the coroutine never completes.

            viewModel.loadUsers(testDispatcher)

            testDispatcher.scheduler.advanceUntilIdle() //imp line to complete the coroutines,
            // Without this, the coroutine stays suspended and the test times out.

            job.join() // ensures collection completes

            emitted shouldBe listOf(
                UiState.Loading,
                UiState.Success(dummyData1)
            )
        }
    }

    test("should emit Loading initially") {
        runTest {
            val mockApi = mockk<UserApi>()
            val mockUserList = emptyList<UserModelItem>()
            val mockService = mockk<UserService>(relaxed = true)
            val repo = UserRepository(mockService)
            coEvery { mockApi.getUsers() } returns mockUserList

            val viewModel = MainViewModel(repo)
            viewModel.loadUsers()
            val initialState = viewModel.users.value

            initialState shouldBe UiState.Loading
        }
    }
    test("should emit Loading and Failure when repository throws exception") {
        runTest {
            println("should emit Loading and Failure $this")
            val mockApi = mockk<UserApi>()
            val mockService = mockk<UserService>()
            val repo = UserRepository(mockService)
            coEvery { mockApi.getUsers() } throws RuntimeException("Network error")
            coEvery { repo.getUserList() } throws RuntimeException("Network error")
            // Act
            val viewModel = MainViewModel(repo)

            val emitted = mutableListOf<UiState<List<UserModelItem>>>()

            val job = launch {
                viewModel.users
                    .take(2) // Loading + Success
                    .toList(emitted)
            } // If you accidentally use collect {} or forget take(n), the coroutine never completes.

            viewModel.loadUsers(testDispatcher)

            testDispatcher.scheduler.advanceUntilIdle() //imp line to complete the coroutines,
            // Without this, the coroutine stays suspended and the test times out.

            job.join() // ensures collection completes

            emitted shouldBe listOf(
                UiState.Loading,
                UiState.Failure("Network error")
            )
        }
    }
})
