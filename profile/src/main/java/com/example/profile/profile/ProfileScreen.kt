package com.example.profile.profile
import org.koin.androidx.compose.koinViewModel

import android.content.res.Configuration
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.koin.androidx.compose.koinViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavHostController
import com.example.core.navigation.profile.ProfileNavigationRoutes
import com.example.core.ui.base.BaseComposeScreen
import com.example.core.ui.base.MediumSpacer
import com.example.core.ui.base.Orientation
import com.example.core.ui.components.ToolbarConfiguration
import com.example.core.ui.dialogs.AlertDialogMessagesConfig
import com.example.core.ui.dialogs.AlertKindOfMessage
import com.example.core.ui.dialogs.BaseAlertDialogMessages
import com.example.core.ui.dialogs.IsTwoButtonsAlert
import com.example.core.ui.theme.SkedulyComposeTheme
import com.example.domain.perfil.MENU
import com.example.domain.perfil.ProfileItem
import com.example.profile.ProfileMenuProvider
import com.example.profile.R
import kotlinx.coroutines.flow.collectLatest

@Composable
fun ProfileScreen(
    navController: NavHostController,
    onCloseApp: () -> Unit,
    profileViewModel: ProfileViewModel = koinViewModel()
) {
    val onEvents = profileViewModel::onEvents
    val uiState by profileViewModel.uiState.collectAsStateWithLifecycle()
    LaunchedEffect(Unit) {
        profileViewModel.effects.collectLatest {
            when (it) {
                ProfileEffects.CloseAndOpenActivity -> {
                    onCloseApp()
                }

                ProfileEffects.NavigateToContacts -> {
                    navController.navigate(ProfileNavigationRoutes.ContactsRoute)
                }

                ProfileEffects.NavigateToHistory -> {
                    navController.navigate(ProfileNavigationRoutes.AppointmentHistoryRoute)
                }

                ProfileEffects.NavigateToProfile -> {
                    navController.navigate(ProfileNavigationRoutes.UserProfileRoute)
                }

                ProfileEffects.NavigateToTermAndCondictions -> {
                    navController.navigate(ProfileNavigationRoutes.TermsAndConditionsRoute)
                }
            }
        }
    }
    BaseComposeScreen(
        navController = navController,
        toolbarConfiguration =
            ToolbarConfiguration(
                showToolbar = true,
                isWithBackIcon = true,
                title =
                    stringResource(
                        id = R.string.perfil
                    )
            )
    ) {
        ProfileScreenContent(
            modifier = Modifier,
            email = uiState.user.orEmpty(),
            elementsProfile = ProfileMenuProvider.getMenusProfile()
        ) { itemProfile ->
            when (itemProfile.menu) {
                MENU.PROFILE -> {
                    onEvents(ProfileEvents.OnProfileClicked)
                }

                MENU.HISTORY -> {
                    onEvents(ProfileEvents.OnHistoricalClicked)
                }

                MENU.CONTACTS -> {
                    onEvents(ProfileEvents.OnContactClicked)
                }

                MENU.TERMS_AND_CONDITIONS -> {
                    onEvents(ProfileEvents.OnTermAndCondictionsClicked)
                }

                MENU.CLOSE_SESSION -> {
                    onEvents(ProfileEvents.OnCloseSession)
                }
            }
        }
        if (uiState.showAlertCloseSession) {
            DialogCloseSession(onEvents = onEvents)
        }
    }
}

@Composable
private fun DialogCloseSession(onEvents: (event: ProfileEvents) -> Unit) {
    BaseAlertDialogMessages(
        onDismissRequest = {
            onEvents(ProfileEvents.OnDismissDialog)
        },
        alertDialogMessagesConfig =
            AlertDialogMessagesConfig(
                title = R.string.cerrar_session,
                bodyMessage = stringResource(R.string.seguro_que_deseas_cerrar_sesion),
                kindOfMessage = AlertKindOfMessage.WARING,
                isTwoButtonsAlert =
                    IsTwoButtonsAlert(
                        clickOnCancel = {
                            onEvents(ProfileEvents.OnCancel)
                        },
                        clickOnAccept = {
                            onEvents(ProfileEvents.OnConfirmClicked)
                        }
                    )
            )
    )
}

@Composable
private fun ProfileScreenContent(
    modifier: Modifier = Modifier,
    email: String,
    elementsProfile: List<ProfileItem>,
    clickOnItemProfile: (ProfileItem) -> Unit = {}
) {
    Column(
        modifier =
            modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background)
    ) {
        Box(
            modifier =
                Modifier
                    .fillMaxHeight(0.4f)
                    .fillMaxWidth()
        ) {
            Image(
                modifier =
                    Modifier
                        .size(100.dp)
                        .align(Alignment.Center),
                painter = painterResource(id = R.drawable.perfil),
                contentDescription = null
            )
            Text(
                modifier =
                    Modifier
                        .align(Alignment.TopCenter)
                        .padding(top = 24.dp),
                text = email,
                fontSize = 20.sp,
                color = MaterialTheme.colorScheme.onBackground
            )
        }
        LazyColumn(
            modifier =
                Modifier
                    .border(
                        shape = RoundedCornerShape(topStart = 16.dp, topEnd = 16.dp),
                        border = BorderStroke(0.dp, MaterialTheme.colorScheme.surface)
                    ).background(MaterialTheme.colorScheme.surface)
                    .fillMaxHeight()
        ) {
            items(
                items = elementsProfile,
                key = { it.nameResId }
            ) { mProfile ->
                ItemProfile(elementProfile = mProfile) {
                    clickOnItemProfile(mProfile)
                }
            }
        }
    }
}

@Composable
private fun ItemProfile(
    elementProfile: ProfileItem,
    clickOnItem: () -> Unit
) {
    Card(
        modifier =
            Modifier
                .fillMaxWidth()
                .padding(8.dp),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant),
        onClick = { clickOnItem.invoke() }
    ) {
        Row(
            modifier = Modifier,
            verticalAlignment = Alignment.CenterVertically
        ) {
            MediumSpacer(orientation = Orientation.HORIZONTAL)
            Image(
                modifier =
                    Modifier
                        .height(50.dp)
                        .width(50.dp),
                painter = painterResource(id = elementProfile.image),
                contentDescription = null
            )
            MediumSpacer(orientation = Orientation.HORIZONTAL)
            Text(
                text = stringResource(id = elementProfile.nameResId),
                fontSize = 20.sp,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Spacer(Modifier.weight(1f))
            Icon(
                modifier = Modifier.padding(end = 16.dp),
                painter = painterResource(id = R.drawable.ic_baseline_arrow_forward_24),
                contentDescription = null,
                tint = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
@Preview(name = "Light Mode", showBackground = true)
@Preview(name = "Dark Mode", showBackground = true, uiMode = Configuration.UI_MODE_NIGHT_YES)
private fun ProfileScreenPreview() {
    SkedulyComposeTheme {
        ProfileScreenContent(
            email = "android@gmail.com",
            elementsProfile = ProfileMenuProvider.getMenusProfile()
        )
    }
}
