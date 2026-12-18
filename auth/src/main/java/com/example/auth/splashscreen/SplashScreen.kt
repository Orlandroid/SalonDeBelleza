package com.example.auth.splashscreen
import org.koin.androidx.compose.koinViewModel

import android.content.res.Configuration
import androidx.activity.compose.LocalActivity
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.koin.androidx.compose.koinViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import com.example.auth.R
import com.example.core.navigation.auth.AuthNavigationRoutes
import com.example.core.ui.base.BaseComposeScreen
import com.example.core.ui.components.ToolbarConfiguration
import com.example.core.ui.dialogs.AlertDialogMessagesConfig
import com.example.core.ui.dialogs.AlertKindOfMessage
import com.example.core.ui.dialogs.BaseAlertDialogMessages
import com.example.core.ui.dialogs.ProgressDialog
import com.example.core.ui.theme.SkedulyComposeTheme

@Composable
fun SplashScreen(
    viewModel: SplashScreenViewModel = koinViewModel(),
    navController: NavController,
    goToScheduleNav: () -> Unit
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    val activity = LocalActivity.current

    if (state.isDeviceRooted) {
        val config =
            AlertDialogMessagesConfig(
                kindOfMessage = AlertKindOfMessage.ERROR,
                title = R.string.error,
                bodyMessage = stringResource(R.string.security_warning_rooted_device),
                onConfirmation = {
                    activity?.finish()
                }
            )
        BaseAlertDialogMessages(alertDialogMessagesConfig = config)
    } else if (state.isLoading) {
        ProgressDialog()
    } else {
        if (state.isUserLoggedIn) {
            goToScheduleNav.invoke()
        } else {
            navController.navigate(AuthNavigationRoutes.LoginRoute)
        }
    }
    BaseComposeScreen(
        navController = navController,
        toolbarConfiguration = ToolbarConfiguration(showToolbar = false)
    ) {
        SplashScreenContent()
    }
}

@Composable
private fun SplashScreenContent() {
    Column(
        modifier =
            Modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.primary),
        verticalArrangement = Arrangement.Center
    ) {
        Spacer(Modifier.weight(1f))
        Text(
            color = MaterialTheme.colorScheme.onPrimary,
            textAlign = TextAlign.Center,
            fontWeight = FontWeight.Bold,
            fontSize = 40.sp,
            text = stringResource(id = R.string.skeduly),
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(Modifier.weight(1f))
        Image(
            alignment = Alignment.Center,
            modifier =
                Modifier
                    .height(300.dp)
                    .fillMaxWidth(),
            painter = painterResource(id = R.drawable.logo),
            contentDescription = "ImageSplashScreen"
        )
        Spacer(Modifier.weight(1f))
        Spacer(Modifier.weight(1f))
    }
}

@Composable
@Preview(name = "Light Mode", showBackground = true)
@Preview(name = "Dark Mode", showBackground = true, uiMode = Configuration.UI_MODE_NIGHT_YES)
fun SplashScreenContentPreview() {
    SkedulyComposeTheme {
        SplashScreenContent()
    }
}
