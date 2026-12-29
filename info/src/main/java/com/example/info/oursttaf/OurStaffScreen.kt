package com.example.info.oursttaf

import org.koin.androidx.compose.koinViewModel

import android.content.res.Configuration
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.koin.androidx.compose.koinViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import coil.compose.AsyncImage
import com.example.core.ui.base.BaseComposeScreen
import com.example.core.ui.base.BaseScreenState
import com.example.core.ui.base.getContentOrNull
import com.example.core.ui.components.BaseErrorScreen
import com.example.core.ui.components.ToolbarConfiguration
import com.example.core.ui.dialogs.ProgressDialog
import com.example.core.ui.theme.SkedulyComposeTheme
import com.example.info.R

@Composable
fun OurStaffScreen(
    navController: NavController,
    ourStaffViewModel: OurStaffViewModel = koinViewModel()
) {
    val uiState = ourStaffViewModel.state.collectAsStateWithLifecycle()
    when (uiState.value) {
        BaseScreenState.OnLoading -> {
            ProgressDialog()
        }

        is BaseScreenState.OnContent -> {
            BaseComposeScreen(
                navController = navController,
                toolbarConfiguration = ToolbarConfiguration(title = stringResource(R.string.nuestro_staff))
            ) {
                uiState.value.getContentOrNull()?.let {
                    OurStaffScreenContent(users = it.staffs.toUserUiList())
                }
            }
        }

        is BaseScreenState.OnError -> {
            BaseErrorScreen()
        }
    }
}

@Composable
private fun OurStaffScreenContent(
    modifier: Modifier = Modifier,
    users: List<UserUi>
) {
    Column(
        modifier =
            modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background)
    ) {
        Column(modifier = Modifier.fillMaxHeight(0.15f)) {
            Text(
                modifier =
                    Modifier
                        .fillMaxWidth()
                        .padding(top = 8.dp),
                fontSize = 24.sp,
                textAlign = TextAlign.Center,
                text = stringResource(id = R.string.nuestro_staff),
                color = MaterialTheme.colorScheme.onBackground
            )
        }
        Card(
            modifier = Modifier.fillMaxHeight(),
            colors =
                CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.surface
                )
        ) {
            LazyColumn {
                items(items = users, key = { it.email }) { user ->
                    OurStaffItem(user)
                }
            }
        }
    }
}

@Composable
private fun OurStaffItem(user: UserUi) {
    Card(
        modifier =
            Modifier
                .fillMaxWidth()
                .padding(8.dp),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
    ) {
        Row(
            modifier =
                Modifier
                    .fillMaxWidth()
                    .height(IntrinsicSize.Max)
        ) {
            AsyncImage(
                modifier =
                    Modifier
                        .size(100.dp)
                        .fillMaxHeight(),
                model = user.image,
                contentDescription = "ImageOurStaff"
            )
            Column(
                modifier =
                    Modifier
                        .padding(start = 8.dp)
                        .fillMaxHeight(),
                verticalArrangement = Arrangement.Center
            ) {
                Text(
                    text = "${user.firstName} ${user.lastName}",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Text(
                    text = user.email,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Text(
                    text = user.address,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}

@Composable
@Preview(name = "Light Mode", showBackground = true)
@Preview(name = "Dark Mode", showBackground = true, uiMode = Configuration.UI_MODE_NIGHT_YES)
private fun OurStaffScreenContentPreview() {
    SkedulyComposeTheme {
        val user =
            UserUi(
                firstName = "Naruto",
                "Uzumaki",
                "android@gmail.com",
                address = "Mexico",
                image = ""
            )
        OurStaffScreenContent(
            users =
                listOf(
                    user,
                    user.copy(email = "android4@gmail.com"),
                    user.copy(email = "android1@gmail.com"),
                    user.copy(email = "android2@gmail.com")
                )
        )
    }
}
