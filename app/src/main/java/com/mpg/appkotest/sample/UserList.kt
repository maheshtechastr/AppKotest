package com.mpg.appkotest.sample

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.foundation.lazy.items
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.mpg.appkotest.sample.model.UserModelItem
import com.mpg.appkotest.sample.model.dummyData1
import com.mpg.appkotest.ui.theme.AppKotestTheme

@Composable
fun UserList(userList: List<UserModelItem>) {
    LazyColumn(
        modifier = Modifier.padding(16.dp)
    ) {
        items(userList) { user ->
            Column(modifier = Modifier
                .padding(4.dp)
                .border(4.dp, Color.LightGray)
                .padding(16.dp)) {
                Text(
                    text = "Hello ${user.name}!",
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(70.dp),
                    textAlign = TextAlign.Unspecified,
                    fontSize = 40.sp,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
                Row {
                    Text(
                        text = "Company: ${user.company.name}!",
                        textAlign = TextAlign.Left,
                        fontSize = 20.sp,
                        maxLines = 1,
                        color = Color.Gray,
                        overflow = TextOverflow.Ellipsis
                    )
                    Spacer(modifier = Modifier.weight(1f))
                    Text(
                        text = "Mob: ${user.phone}!",
                        textAlign = TextAlign.Right,
                        fontSize = 20.sp,
                        maxLines = 1,
                        color = Color.Gray,
                        overflow = TextOverflow.Ellipsis
                    )
                }
                Text(
                    text = "Email: ${user.email}!",
                    textAlign = TextAlign.Left,
                    fontSize = 20.sp,
                    maxLines = 1,
                    color = Color.DarkGray,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    AppKotestTheme {
        UserList(dummyData1)
    }
}

