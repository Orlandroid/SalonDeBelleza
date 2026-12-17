package com.example.profile.historialdetail

import android.content.res.Configuration
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import com.example.core.ui.base.BaseComposeScreen
import com.example.core.ui.base.BaseScreenState
import com.example.core.ui.base.getContentOrNull
import com.example.core.ui.components.BaseErrorScreen
import com.example.core.ui.components.ToolbarConfiguration
import com.example.core.ui.dialogs.ProgressDialog
import com.example.core.ui.theme.SkedulyComposeTheme
import com.example.domain.entities.local.AppointmentObject
import com.example.profile.R

@Composable
fun HistoryDetailScreen(
    navController: NavController,
    appointmentId: String,
    viewModel: HistoryDetailViewModel =
        hiltViewModel(
            creationCallback = { factory: HistoryDetailViewModelFactory ->
                factory.create(
                    appointmentId = appointmentId
                )
            }
        )
) {
    val uiState = viewModel.uiState.collectAsStateWithLifecycle()

    when (uiState.value) {
        is BaseScreenState.OnContent<*> -> {
            uiState.value.getContentOrNull().let { state ->
                if (state != null) {
                    BaseComposeScreen(
                        navController = navController,
                        toolbarConfiguration = ToolbarConfiguration(title = stringResource(R.string.history_detail))
                    ) {
                        val appointment = state.appointment
                        appointment?.let {
                            HistoryDetailContent(appointment = it)
                        }
                    }
                } else {
                    BaseErrorScreen()
                }
            }
        }

        is BaseScreenState.OnLoading -> ProgressDialog()
        is BaseScreenState.OnError -> BaseErrorScreen()
    }
}

@Composable
private fun HistoryDetailContent(appointment: AppointmentObject) {
    Container {
        Card(
            modifier =
                Modifier
                    .padding(all = 8.dp)
                    .fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
        ) {
            Column(
                modifier = Modifier.fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Spacer(modifier = Modifier.height(16.dp))
                Image(
                    painter = painterResource(id = R.drawable.tienda),
                    contentDescription = stringResource(R.string.cd_establishment_image)
                )
                TextHistory(
                    text =
                        stringResource(
                            R.string.establishment_label,
                            appointment.establishment
                        )
                )
                TextHistory(text = stringResource(R.string.employee_label, appointment.employee))
                TextHistory(text = stringResource(R.string.service_label, appointment.service))
                TextHistory(text = stringResource(R.string.hour_label, appointment.hour))
                TextHistory(text = stringResource(R.string.date_label, appointment.date))
                Spacer(modifier = Modifier.height(16.dp))
            }
        }
    }
}

@Composable
private fun Container(content: @Composable ColumnScope.() -> Unit) {
    Column(
        modifier =
            Modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
        content = content
    )
}

@Composable
private fun TextHistory(text: String) {
    Text(
        textAlign = TextAlign.Center,
        text = text,
        color = MaterialTheme.colorScheme.onSurface,
        fontSize = 18.sp,
        modifier = Modifier.padding(top = 16.dp)
    )
}

@Composable
@Preview(name = "Light Mode", showBackground = true)
@Preview(name = "Dark Mode", showBackground = true, uiMode = Configuration.UI_MODE_NIGHT_YES)
private fun HistoryDetailContentPreview() {
    SkedulyComposeTheme {
        HistoryDetailContent(
            appointment =
                AppointmentObject(
                    establishment = "Zacatecas",
                    employee = "Diego",
                    service = "Delineado de barba y bigote, o cejas",
                    hour = "16:00 pm",
                    date = "01/01/2025"
                )
        )
    }
}
