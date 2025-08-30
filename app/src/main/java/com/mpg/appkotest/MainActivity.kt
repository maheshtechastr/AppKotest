package com.mpg.appkotest

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.mpg.appkotest.sample.model.UserModelItem
import com.mpg.appkotest.sample.MainViewModel
import com.mpg.appkotest.sample.UiState
import com.mpg.appkotest.sample.UserList
import com.mpg.appkotest.sudoku.SudokuScreen
import com.mpg.appkotest.ui.theme.AppKotestTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AppKotestTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
//                    val viewModel: MainViewModel = viewModel(
//                        factory = UserViewModelFactory(
//                            UserRepository(UserService())
//                        )
//                    )
//                    Greeting(
//                        viewModel = viewModel,
//                        modifier = Modifier.padding(innerPadding)
//                    )
                    SudokuScreen(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Composable
fun Greeting(viewModel: MainViewModel = viewModel(), modifier: Modifier = Modifier) {
    LaunchedEffect(Unit) {
        viewModel.loadUsers()
    }
    val userState = viewModel.users.collectAsState()

    when (userState.value) {
        is UiState.Loading -> {
            ProgressBarScreen(modifier)
        }

        is UiState.Failure -> {
            val message = (userState.value as UiState.Failure).message
            ErrorScreen(message)
        }

        is UiState.Success<*> -> {
            val userList = (userState.value as UiState.Success<List<UserModelItem>>).data
            println("Users => $userList")
            UserList(userList)
        }
    }

}

@Composable
fun ProgressBarScreen(modifier: Modifier) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .fillMaxHeight()
            .padding(16.dp),
        contentAlignment = Alignment.Center
    ) {
        CircularProgressIndicator(
            modifier = modifier
                .height(200.dp)
                .width(200.dp)
                .padding(16.dp),
        )
    }
}

@Preview(showBackground = true)
@Composable
fun ProgressBarScreenPreview() {
    AppKotestTheme {
        ProgressBarScreen(Modifier)
    }
}

@Composable
fun ErrorScreen(message: String) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .fillMaxHeight()
            .padding(16.dp),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = "Hello ${message}!",
            modifier = Modifier,
            fontSize = 16.sp,
            color = Color.Red,
            textDecoration = TextDecoration.Underline
        )
    }
}

@Preview(showBackground = true)
@Composable
fun ErrorScreenPreview() {
    AppKotestTheme {
        ErrorScreen("This is dummy error!")
    }
}