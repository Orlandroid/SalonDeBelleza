package com.example.scheduleappointment.schedule
import org.koin.androidx.compose.koinViewModel

import android.content.res.Configuration
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CalendarToday
import androidx.compose.material.icons.filled.ContentCut
import androidx.compose.material.icons.filled.Place
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedCard
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.koin.androidx.compose.koinViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import coil.compose.AsyncImage
import com.example.core.navigation.schedule.ScheduleNavigationRoutes
import com.example.core.ui.base.BaseComposeScreen
import com.example.core.ui.base.MyDatePickerDialog
import com.example.core.ui.components.ToolbarConfiguration
import com.example.core.ui.theme.SkedulyComposeTheme
import com.example.core.util.toCurrencyString
import com.example.domain.AvailabilitySlot
import com.example.domain.entities.remote.migration.Staff
import com.example.model.state.models.Currency
import com.example.scheduleappointment.R
import kotlinx.coroutines.flow.collectLatest

@Composable
fun ScheduleScreen(
    navController: NavController,
    scheduleScreenViewmodel: ScheduleScreenViewmodel = koinViewModel()
) {
    val uiState by scheduleScreenViewmodel.uiState.collectAsStateWithLifecycle()
    val onEvents = scheduleScreenViewmodel::onEvents
    LaunchedEffect(Unit) {
        scheduleScreenViewmodel.effects.collectLatest {
            when (it) {
                ScheduleScreenEffects.NavigateToConfirmationScreen -> {
                    navController.navigate(ScheduleNavigationRoutes.ScheduleConfirmationRoute)
                }
            }
        }
    }
    BaseComposeScreen(
        navController = navController,
        toolbarConfiguration = ToolbarConfiguration(title = stringResource(R.string.agendar_hora))
    ) {
        if (uiState.showDateDialog) {
            MyDatePickerDialog(
                onDismiss = {
                    onEvents(ScheduleScreenEvents.OnDismissDate)
                },
                onDateSelected = { dateSelected ->
                    onEvents(ScheduleScreenEvents.OnConfirmDate(dateSelected))
                }
            )
        }
        ScheduleScreenContent(
            date = uiState.dateAppointment,
            time = uiState.hourAppointment,
            onEvents = onEvents,
            state = uiState
        )
    }
}

@Composable
private fun ScheduleScreenContent(
    modifier: Modifier = Modifier,
    state: ScheduleScreenUiState,
    date: String,
    time: String,
    onEvents: (event: ScheduleScreenEvents) -> Unit
) {
    Column(
        modifier =
            modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background)
                .padding(horizontal = 16.dp)
                .verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.Top
    ) {
        Spacer(modifier = Modifier.height(24.dp))
        StaffInfo(
            image = state.currentStaff?.image_url.orEmpty(),
            name = state.currentStaff?.name.orEmpty(),
            branch = state.branchName.orEmpty(),
            services = state.selectedService?.name ?: "",
            price = (state.selectedService?.precio?.toLong() ?: 0L)
        )
        Spacer(modifier = Modifier.height(24.dp))
        ScheduleInputs(
            date = date,
            time = time,
            availableSlots = state.availableSlots,
            isLoadingSlots = state.isLoadingSlots,
            onEvents = onEvents
        )
        Spacer(modifier = Modifier.height(24.dp))
    }
}

@Composable
private fun StaffInfo(
    image: String,
    name: String,
    branch: String,
    services: String,
    price: Long
) {
    ElevatedCard(
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        shape = MaterialTheme.shapes.large,
        colors = CardDefaults.elevatedCardColors(containerColor = MaterialTheme.colorScheme.surface),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier =
                Modifier
                    .fillMaxWidth()
                    .padding(vertical = 24.dp, horizontal = 16.dp)
        ) {
            AsyncImage(
                model = image,
                contentDescription = stringResource(R.string.cd_staff_photo, name),
                modifier =
                    Modifier
                        .size(96.dp)
                        .clip(CircleShape)
                        .background(MaterialTheme.colorScheme.surfaceVariant)
            )
            Spacer(modifier = Modifier.height(16.dp))
            Text(
                text = name,
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.SemiBold,
                color = MaterialTheme.colorScheme.onSurface
            )
            Spacer(modifier = Modifier.height(4.dp))
            InfoRow(icon = Icons.Default.Place, text = branch)
            Spacer(modifier = Modifier.height(4.dp))
            InfoRow(icon = Icons.Default.ContentCut, text = services)

            Spacer(modifier = Modifier.height(16.dp))
            HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = price.toCurrencyString(Currency.USD),
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary
            )
        }
    }
}

@Composable
private fun InfoRow(
    icon: ImageVector,
    text: String
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(6.dp)
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.size(16.dp)
        )
        Text(
            text = text,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

@Composable
private fun ScheduleInputs(
    date: String,
    time: String,
    availableSlots: List<AvailabilitySlot>,
    isLoadingSlots: Boolean,
    onEvents: (event: ScheduleScreenEvents) -> Unit
) {
    OutlinedCard(
        shape = RoundedCornerShape(28.dp),
        modifier = Modifier.fillMaxWidth(),
        colors =
            CardDefaults.outlinedCardColors(
                containerColor = MaterialTheme.colorScheme.surface
            )
    ) {
        Column(
            modifier =
                Modifier
                    .fillMaxWidth()
                    .padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text(
                text = stringResource(R.string.appointment_details),
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurface
            )

            InputDate(currentDate = date) {
                onEvents(ScheduleScreenEvents.OnDateSelected)
            }

            TimeSlotSelection(
                slots = availableSlots,
                selectedTime = time,
                isLoading = isLoadingSlots,
                onTimeSelected = { onEvents(ScheduleScreenEvents.OnConfirmTime(it)) }
            )

            Spacer(modifier = Modifier.height(4.dp))
            NextButton(enabled = date.isNotBlank() && time.isNotBlank()) {
                onEvents(ScheduleScreenEvents.OnNextButtonClicked)
            }
        }
    }
}

@Composable
private fun TimeSlotSelection(
    slots: List<AvailabilitySlot>,
    selectedTime: String,
    isLoading: Boolean,
    onTimeSelected: (String) -> Unit
) {
    Column {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(
                text = stringResource(R.string.select_a_time),
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.weight(1f)
            )
            if (isLoading) {
                CircularProgressIndicator(modifier = Modifier.size(16.dp), strokeWidth = 2.dp)
            }
        }
        Spacer(modifier = Modifier.height(8.dp))

        if (slots.isEmpty() && !isLoading) {
            Text(
                text = stringResource(R.string.no_schedules_available),
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.error,
                modifier = Modifier.padding(vertical = 8.dp)
            )
        } else {
            FlowRow(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                slots.forEach { slot ->
                    FilterChip(
                        selected = slot.time == selectedTime,
                        onClick = { onTimeSelected(slot.time) },
                        enabled = slot.isAvailable,
                        label = { Text(text = slot.time) },
                        colors =
                            FilterChipDefaults.filterChipColors(
                                selectedContainerColor = MaterialTheme.colorScheme.primary,
                                selectedLabelColor = MaterialTheme.colorScheme.onPrimary,
                                disabledContainerColor = MaterialTheme.colorScheme.surfaceVariant,
                                disabledLabelColor = MaterialTheme.colorScheme.onSurfaceVariant
                            ),
                        shape = RoundedCornerShape(12.dp)
                    )
                }
            }
        }
    }
}

@Composable
private fun InputDate(
    currentDate: String,
    clickOnIcon: () -> Unit
) {
    OutlinedTextField(
        enabled = false,
        readOnly = true,
        value = currentDate,
        onValueChange = {},
        modifier =
            Modifier
                .fillMaxWidth()
                .clickable { clickOnIcon() },
        shape = MaterialTheme.shapes.medium,
        label = { Text(stringResource(R.string.appointment_date)) },
        placeholder = { Text(stringResource(id = R.string.add_date)) },
        trailingIcon = {
            Icon(
                imageVector = Icons.Default.CalendarToday,
                contentDescription = null,
                modifier = Modifier.clickable { clickOnIcon() }
            )
        },
        colors =
            OutlinedTextFieldDefaults.colors(
                disabledTextColor = MaterialTheme.colorScheme.onSurface,
                disabledBorderColor = MaterialTheme.colorScheme.outline,
                disabledTrailingIconColor = MaterialTheme.colorScheme.primary,
                disabledPlaceholderColor = MaterialTheme.colorScheme.onSurfaceVariant,
                disabledLabelColor = MaterialTheme.colorScheme.onSurfaceVariant
            )
    )
}

@Composable
private fun NextButton(
    enabled: Boolean,
    goToConfirmationScreen: () -> Unit
) {
    Button(
        onClick = { goToConfirmationScreen() },
        enabled = enabled,
        modifier =
            Modifier
                .fillMaxWidth()
                .height(52.dp),
        shape = MaterialTheme.shapes.medium,
        colors =
            ButtonDefaults.buttonColors(
                containerColor = MaterialTheme.colorScheme.primary,
                contentColor = MaterialTheme.colorScheme.onPrimary
            )
    ) {
        Text(
            text = stringResource(id = R.string.next),
            fontSize = 16.sp,
            fontWeight = FontWeight.SemiBold
        )
    }
}

@Composable
@Preview(name = "Light Mode", showBackground = true, showSystemUi = true)
@Preview(name = "Dark Mode", showBackground = true, uiMode = Configuration.UI_MODE_NIGHT_YES)
private fun ScheduleScreenContentPreview() {
    SkedulyComposeTheme {
        ScheduleScreenContent(
            date = "12/07/2024",
            time = "10:30",
            state =
                ScheduleScreenUiState(
                    branchName = "Zacatecas",
                    currentStaff =
                        Staff(
                            id = "",
                            name = "Orlando",
                            gender = "male",
                            image_url = "",
                            rating = 4
                        ),
                    availableSlots =
                        listOf(
                            AvailabilitySlot("10:00", isAvailable = true),
                            AvailabilitySlot("10:30", isAvailable = false),
                            AvailabilitySlot("11:00", isAvailable = true)
                        )
                ),
            onEvents = {}
        )
    }
}
