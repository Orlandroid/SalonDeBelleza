package com.example.auth.signup
import org.koin.androidx.compose.koinViewModel

import android.content.res.Configuration
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Cake
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import org.koin.androidx.compose.koinViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavHostController
import com.example.auth.R
import com.example.core.navigation.auth.AuthNavigationRoutes
import com.example.core.ui.base.BaseComposeScreen
import com.example.core.ui.base.MyDatePickerDialog
import com.example.core.ui.components.BaseOutlinedTextField
import com.example.core.ui.components.InputError
import com.example.core.ui.components.ToolbarConfiguration
import com.example.core.ui.theme.SkedulyComposeTheme
import com.example.domain.KindOfMessage
import kotlinx.coroutines.flow.collectLatest

@Composable
fun SignUpScreen(
    navHostController: NavHostController,
    signUpViewModel: SignUpViewModel = koinViewModel()
) {
    val snackBarHostState = remember { SnackbarHostState() }
    val state = signUpViewModel.state.collectAsStateWithLifecycle()
    val successMessage = stringResource(R.string.sign_up_success)
    val errorMessage = stringResource(R.string.sign_up_error)

    LaunchedEffect(Unit) {
        signUpViewModel.effects.collectLatest {
            when (it) {
                SignUpSideEffects.NavigateToLoginScreen -> {
                    navHostController.navigate(AuthNavigationRoutes.LoginRoute)
                }

                is SignUpSideEffects.ShowSnackBar -> {
                    val message =
                        when (it.kindOfMessage) {
                            KindOfMessage.ERROR -> {
                                errorMessage
                            }

                            KindOfMessage.SUCCESS -> {
                                successMessage
                            }
                        }

                    snackBarHostState.showSnackbar(message)
                }
            }
        }
    }
    if (state.value.showDatePicker) {
        MyDatePickerDialog(onDismiss = {
            signUpViewModel.onEvents(SingUpEvents.OnCloseDatePicker)
        }, onDateSelected = {
            signUpViewModel.onEvents(SingUpEvents.OnDateSelected(birthday = it))
        })
    }
    BaseComposeScreen(
        snackBarHostState = snackBarHostState,
        navController = navHostController,
        toolbarConfiguration =
            ToolbarConfiguration(
                showToolbar = false,
                title = stringResource(id = R.string.signUp)
            )
    ) {
        SignUpScreenContent(
            modifier = Modifier,
            uiState = state.value,
            onEvents = { event ->
                signUpViewModel.onEvents(event)
            }
        )
    }
}

@Composable
private fun SignUpScreenContent(
    modifier: Modifier = Modifier,
    uiState: SignUpUiState,
    onEvents: (SingUpEvents) -> Unit
) {
    ContainerSignUp {
        val logoImage = painterResource(id = R.drawable.logo)
        Image(
            painter = logoImage,
            contentDescription = "SkedulyImage",
            modifier.size(150.dp)
        )
        InputName(
            value = uiState.name,
            onValueChange = {
                onEvents(SingUpEvents.OnNameChange(name = it))
            }
        )
        InputPhone(
            value = uiState.phone,
            showError = uiState.showErrorPhone,
            onValueChange = {
                onEvents(SingUpEvents.OnPhoneChange(phone = it))
            }
        )
        InputEmail(
            value = uiState.email,
            showError = uiState.showErrorEmail,
            onValueChange = {
                onEvents(SingUpEvents.OnEmailChange(email = it))
            }
        )
        InputPassword(
            value = uiState.password,
            showError = uiState.showErrorPassword,
            onValueChange = {
                onEvents(SingUpEvents.OnPasswordChange(password = it))
            }
        )
        InputBirthday(
            value = uiState.birthday,
            onEvents = onEvents
        )
        Spacer(modifier = Modifier.weight(1f))
        ButtonSignUp(
            isEnabled = uiState.isEnableButton,
            isLoading = uiState.isLoading,
            onClick = {
                onEvents(SingUpEvents.OnSignUpClick)
            }
        )
    }
}

@Composable
private fun ContainerSignUp(content: @Composable ColumnScope.() -> Unit) {
    Column(
        modifier =
            Modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background)
                .padding(8.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        content()
    }
}

@Composable
private fun ButtonSignUp(
    modifier: Modifier = Modifier,
    isEnabled: Boolean,
    onClick: () -> Unit,
    isLoading: Boolean
) {
    Button(
        modifier = modifier.fillMaxWidth(),
        enabled = isEnabled,
        onClick = onClick,
        colors =
            ButtonDefaults.buttonColors(
                containerColor = MaterialTheme.colorScheme.primary,
                contentColor = MaterialTheme.colorScheme.onPrimary
            )
    ) {
        if (isLoading) {
            CircularProgressIndicator(Modifier.size(40.dp))
        } else {
            Text(text = stringResource(id = R.string.registrarse))
        }
    }
}

@Composable
private fun InputName(
    modifier: Modifier = Modifier,
    value: String,
    onValueChange: (value: String) -> Unit
) {
    BaseOutlinedTextField(
        modifier = modifier,
        text = stringResource(R.string.nombre),
        value = value,
        onValueChange = onValueChange
    )
}

@Composable
private fun InputPhone(
    modifier: Modifier = Modifier,
    value: String,
    showError: Boolean,
    onValueChange: (value: String) -> Unit
) {
    BaseOutlinedTextField(
        modifier = modifier,
        inputError =
            if (showError) {
                InputError(
                    errorText = stringResource(R.string.error_phone)
                )
            } else {
                null
            },
        text = stringResource(R.string.phone),
        keyboardType = KeyboardType.Number,
        imageVector = Icons.Filled.Phone,
        value = value,
        onValueChange = {
            onValueChange.invoke(it)
        }
    )
}

@Composable
private fun InputEmail(
    modifier: Modifier = Modifier,
    value: String,
    showError: Boolean,
    onValueChange: (value: String) -> Unit
) {
    BaseOutlinedTextField(
        modifier = modifier,
        inputError =
            if (showError) {
                InputError(
                    errorText = stringResource(R.string.error_email)
                )
            } else {
                null
            },
        text = "example@gmail.com",
        keyboardType = KeyboardType.Email,
        imageVector = Icons.Filled.Email,
        value = value,
        onValueChange = onValueChange
    )
}

@Composable
private fun InputPassword(
    modifier: Modifier = Modifier,
    value: String,
    showError: Boolean,
    onValueChange: (value: String) -> Unit
) {
    BaseOutlinedTextField(
        modifier = modifier,
        inputError =
            if (showError) {
                InputError(
                    errorText = stringResource(R.string.error_passsword)
                )
            } else {
                null
            },
        text = stringResource(R.string.contraseña),
        keyboardType = KeyboardType.Password,
        imageVector = Icons.Filled.Lock,
        value = value,
        isInputPassword = true,
        onValueChange = {
            onValueChange.invoke(it)
        }
    )
}

@Composable
private fun InputBirthday(
    modifier: Modifier = Modifier,
    value: String,
    onEvents: (SingUpEvents) -> Unit
) {
    BaseOutlinedTextField(
        modifier = modifier,
        text = "dd/mm/aaaa",
        imageVector = Icons.Filled.Cake,
        value = value,
        isEnable = false,
        clickOnIcon = { onEvents(SingUpEvents.OnOpenDatePick) },
        onValueChange = { onEvents(SingUpEvents.OnDateSelected(birthday = it)) }
    )
}

@Composable
@Preview(name = "Light Mode", showBackground = true)
@Preview(name = "Dark Mode", showBackground = true, uiMode = Configuration.UI_MODE_NIGHT_YES)
private fun SignUpScreenPreview() {
    SkedulyComposeTheme {
        SignUpScreenContent(
            modifier = Modifier,
            uiState = SignUpUiState(),
            onEvents = {}
        )
    }
}
