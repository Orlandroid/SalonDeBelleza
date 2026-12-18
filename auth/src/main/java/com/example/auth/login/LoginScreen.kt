package com.example.auth.login
import org.koin.androidx.compose.koinViewModel

import android.content.Context
import android.content.res.Configuration
import android.util.Log
import android.widget.Toast
import androidx.activity.compose.BackHandler
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.ActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.koin.androidx.compose.koinViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import com.airbnb.lottie.compose.LottieAnimation
import com.airbnb.lottie.compose.LottieCompositionSpec
import com.airbnb.lottie.compose.LottieConstants
import com.airbnb.lottie.compose.rememberLottieComposition
import com.example.auth.R
import com.example.auth.forgetpassword.ForgetPasswordDialog
import com.example.core.navigation.AppNavigationRoutes
import com.example.core.navigation.auth.AuthNavigationRoutes
import com.example.core.ui.base.BaseComposeScreen
import com.example.core.ui.components.ToolbarConfiguration
import com.example.core.ui.dialogs.AlertDialogMessagesConfig
import com.example.core.ui.dialogs.AlertKindOfMessage
import com.example.core.ui.dialogs.BaseAlertDialogMessages
import com.example.core.ui.theme.Danger
import com.example.core.ui.theme.SkedulyComposeTheme
import com.google.android.gms.auth.api.signin.GoogleSignIn
import com.google.android.gms.auth.api.signin.GoogleSignInOptions
import com.google.android.gms.common.api.ApiException
import kotlinx.coroutines.flow.collectLatest

private const val WEB_CLIENT_ID =
    "619340747074-93lsb31bhcsp1nkptvkve9rlhecbclnd.apps.googleusercontent.com"

@Composable
fun LoginScreen(
    navController: NavController,
    onCloseApplication: () -> Unit,
    viewModel: LoginViewModel = koinViewModel()
) {
    BackHandler {
        onCloseApplication()
    }
    val uiState by viewModel.state.collectAsStateWithLifecycle()
    val focusManager = LocalFocusManager.current
    val context = LocalContext.current

    val googleSignInLauncher =
        rememberLauncherForActivityResult(
            contract = ActivityResultContracts.StartActivityForResult()
        ) { result ->
            handleGoogleSignInResult(
                result = result,
                context = context,
                onSuccess = { idToken ->
                    viewModel.onEvents(LoginEvents.OnGoogleSignInSuccess(idToken))
                }
            )
        }

    fun launchGoogleSignIn() {
        val gso =
            GoogleSignInOptions
                .Builder(GoogleSignInOptions.DEFAULT_SIGN_IN)
                .requestIdToken(WEB_CLIENT_ID)
                .requestEmail()
                .build()
        val googleSignInClient = GoogleSignIn.getClient(context, gso)
        googleSignInLauncher.launch(googleSignInClient.signInIntent)
    }

    LaunchedEffect(viewModel) {
        viewModel.effects.collectLatest { effect ->
            when (effect) {
                LoginSideEffects.NavigateToSignUp -> {
                    navController.navigate(AuthNavigationRoutes.SingUpRoute)
                }

                LoginSideEffects.NavigateToHomeScreen -> {
                    navController.navigate(AppNavigationRoutes.ScheduleNavigationRoute)
                }

                LoginSideEffects.NavigateToScheduleNav -> {
                    navController.navigate(AppNavigationRoutes.ScheduleNavigationRoute)
                }

                LoginSideEffects.OnCloseFlow -> {
                    onCloseApplication()
                }

                LoginSideEffects.NavigateToAdmin -> {
                    navController.navigate(AppNavigationRoutes.AdminNavigationRoute)
                }
            }
        }
    }
    BaseComposeScreen(
        navController = navController,
        toolbarConfiguration = ToolbarConfiguration(showToolbar = false)
    ) {
        if (uiState.showDialogForgetPassword) {
            ForgetPasswordDialog(
                onDismissRequest = {
                    viewModel.onEvents(LoginEvents.OnCloseDialogForgetPassword)
                }
            )
        }
        if (uiState.showDialogPasswordOrEmailWrong) {
            val config =
                AlertDialogMessagesConfig(
                    kindOfMessage = AlertKindOfMessage.ERROR,
                    title = R.string.error,
                    bodyMessage = stringResource(R.string.error_invalid_user_or_password),
                    onConfirmation = {
                        viewModel.onEvents(LoginEvents.OnCloseErrorDialog)
                    }
                )
            BaseAlertDialogMessages(
                alertDialogMessagesConfig = config
            )
        }
        LoginScreenContent(
            uiState = uiState,
            onEvents = { event ->
                if (event is LoginEvents.OnSignUpWithGoogle) {
                    launchGoogleSignIn()
                } else {
                    viewModel.onEvents(event)
                }
            },
            clearFocus = {
                focusManager.clearFocus()
            }
        )
    }
}

private fun handleGoogleSignInResult(
    result: ActivityResult,
    context: Context,
    onSuccess: (String) -> Unit
) {
    val task = GoogleSignIn.getSignedInAccountFromIntent(result.data)
    try {
        val account = task.getResult(ApiException::class.java)
        account?.idToken?.let { idToken ->
            onSuccess(idToken)
        }
    } catch (e: ApiException) {
        Log.e("GoogleSignIn", "Failed code=${e.statusCode}", e)
        Toast.makeText(context, "Google Sign-In Error: ${e.statusCode}", Toast.LENGTH_LONG).show()
    }
}

@Composable
private fun LoginScreenContent(
    modifier: Modifier = Modifier,
    uiState: LoginUiState,
    onEvents: (LoginEvents) -> Unit,
    clearFocus: () -> Unit
) {
    Column(
        modifier =
            modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background)
                .padding(8.dp)
                .clickable {
                    clearFocus()
                },
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        ImageLogin()
        InputUserName(
            userName = uiState.userName,
            showErrorUserName = uiState.showErrorUserName,
            onEvents = onEvents
        )
        InputPassword(
            userPassword = uiState.password,
            isPasswordVisible = uiState.showPassword,
            showPasswordError = uiState.showErrorPassword,
            onEvents = onEvents
        )
        CheckRememberUser(
            checkedState = uiState.rememberUserName,
            onEvents = onEvents
        )
        Spacer(modifier = Modifier.height(16.dp))
        LoginButton(
            isEnableButton = uiState.isButtonLoginEnable,
            onEvents = onEvents,
            isLoading = uiState.isLoading
        )
        Spacer(modifier = Modifier.height(16.dp))
        Text(
            modifier =
                Modifier.clickable {
                    onEvents(LoginEvents.OnForgetPasswordClick)
                },
            text = stringResource(id = R.string.olvidaste_contraseña),
            color = MaterialTheme.colorScheme.primary
        )
        Spacer(modifier = Modifier.height(16.dp))
        TextOr()
        SignUpButton(onClick = { onEvents(LoginEvents.GoToSignUpScreen) })
        Spacer(modifier = Modifier.height(8.dp))
        GoogleButton(onClick = { onEvents(LoginEvents.OnSignUpWithGoogle) })
    }
}

@Composable
private fun ImageLogin() {
    val isPreview = LocalInspectionMode.current
    if (isPreview) {
        Image(
            painter = painterResource(id = R.drawable.logo),
            contentDescription = null,
            modifier = Modifier.size(150.dp)
        )
    } else {
        val composition by rememberLottieComposition(
            LottieCompositionSpec.RawRes(R.raw.login_icon)
        )
        LottieAnimation(
            enableMergePaths = true,
            iterations = LottieConstants.IterateForever,
            composition = composition,
            modifier =
                Modifier
                    .size(150.dp)
        )
    }
}

@Composable
private fun InputUserName(
    modifier: Modifier = Modifier,
    userName: String,
    showErrorUserName: Boolean,
    onEvents: (LoginEvents) -> Unit
) {
    OutlinedTextField(
        modifier =
            modifier
                .fillMaxWidth()
                .padding(0.dp, 20.dp, 0.dp, 0.dp),
        value = userName,
        onValueChange = {
            onEvents(LoginEvents.OnUserNameChange(name = it))
        },
        leadingIcon = {
            Icon(Icons.Default.Person, contentDescription = "person")
        },
        label = {
            Text(text = stringResource(R.string.username))
        },
        supportingText = {
            if (showErrorUserName) {
                Text(text = stringResource(R.string.error_email), color = Danger)
            }
        },
        singleLine = true
    )
}

@Composable
private fun InputPassword(
    modifier: Modifier = Modifier,
    userPassword: String,
    isPasswordVisible: Boolean,
    showPasswordError: Boolean,
    onEvents: (LoginEvents) -> Unit
) {
    OutlinedTextField(
        modifier =
            modifier
                .fillMaxWidth()
                .padding(0.dp, 20.dp, 0.dp, 0.dp),
        value = userPassword,
        onValueChange = { mPassword ->
            onEvents(LoginEvents.OnPasswordChange(password = mPassword))
        },
        leadingIcon = {
            IconButton(
                onClick = {
                    onEvents(LoginEvents.OnShowPassword(show = !isPasswordVisible))
                }
            ) {
                Icon(
                    imageVector =
                        if (isPasswordVisible) {
                            Icons.Filled.Visibility
                        } else {
                            Icons.Filled.VisibilityOff
                        },
                    contentDescription = "Password Visibility"
                )
            }
        },
        label = {
            Text(text = stringResource(R.string.contraseña))
        },
        visualTransformation =
            if (isPasswordVisible) {
                VisualTransformation.None
            } else {
                PasswordVisualTransformation()
            },
        supportingText = {
            if (showPasswordError) {
                Text(text = stringResource(R.string.error_passsword), color = Danger)
            }
        },
        singleLine = true
    )
}

@Composable
private fun CheckRememberUser(
    modifier: Modifier = Modifier,
    checkedState: Boolean,
    onEvents: (LoginEvents) -> Unit
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = modifier.fillMaxWidth()
    ) {
        Checkbox(
            checked = checkedState,
            onCheckedChange = {
                onEvents(LoginEvents.OnRememberUserChecker(it))
            }
        )
        Text(
            text = stringResource(id = R.string.recuerda_tu_usuario),
            color = MaterialTheme.colorScheme.onBackground
        )
    }
}

@Composable
private fun LoginButton(
    modifier: Modifier = Modifier,
    isEnableButton: Boolean,
    isLoading: Boolean,
    onEvents: (LoginEvents) -> Unit
) {
    OutlinedButton(
        enabled = isEnableButton,
        onClick = {
            onEvents(LoginEvents.OnLoginClick)
        },
        modifier =
            modifier
                .fillMaxWidth()
                .padding(0.dp, 25.dp, 0.dp, 0.dp)
    ) {
        if (isLoading) {
            CircularProgressIndicator(Modifier.size(40.dp))
        } else {
            Text(
                text = stringResource(R.string.log_in),
                modifier =
                    Modifier
                        .fillMaxWidth()
                        .padding(5.dp),
                textAlign = TextAlign.Center,
                fontSize = 20.sp
            )
        }
    }
}

@Composable
private fun TextOr() {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier.padding(8.dp)
    ) {
        Spacer(
            modifier =
                Modifier
                    .height(1.dp)
                    .weight(1F)
                    .background(MaterialTheme.colorScheme.outline)
        )
        Text(
            text = stringResource(R.string.or),
            modifier = Modifier.padding(horizontal = 16.dp),
            color = MaterialTheme.colorScheme.onBackground
        )
        Spacer(
            modifier =
                Modifier
                    .height(1.dp)
                    .weight(1F)
                    .background(MaterialTheme.colorScheme.outline)
        )
    }
}

@Composable
private fun SignUpButton(
    modifier: Modifier = Modifier,
    onClick: () -> Unit = {}
) {
    Button(
        onClick = onClick,
        colors =
            ButtonDefaults.buttonColors(
                containerColor = MaterialTheme.colorScheme.surfaceVariant,
                contentColor = MaterialTheme.colorScheme.onSurfaceVariant
            ),
        modifier = modifier.fillMaxWidth()
    ) {
        Text(
            text = stringResource(id = R.string.sing_up)
        )
    }
}

@Composable
private fun GoogleButton(
    modifier: Modifier = Modifier,
    onClick: () -> Unit = {}
) {
    Button(
        onClick = {
            onClick.invoke()
        },
        colors =
            ButtonDefaults.buttonColors(
                containerColor = MaterialTheme.colorScheme.surfaceVariant,
                contentColor = MaterialTheme.colorScheme.onSurfaceVariant
            ),
        modifier =
            modifier
                .fillMaxWidth()
                .padding(bottom = 8.dp)
    ) {
        Text(
            text = stringResource(id = R.string.ingresar_con_google)
        )
    }
}

@Composable
@Preview(name = "Light Mode", showBackground = true)
@Preview(name = "Dark Mode", showBackground = true, uiMode = Configuration.UI_MODE_NIGHT_YES)
private fun LoginScreenContentPreview() {
    SkedulyComposeTheme {
        LoginScreenContent(uiState = LoginUiState(), onEvents = {}, clearFocus = {})
    }
}
