package com.example.scheduleappointment.schedulestaff
import org.koin.androidx.compose.koinViewModel

import android.content.res.Configuration
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.koin.androidx.compose.koinViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import com.example.core.navigation.schedule.ScheduleNavigationRoutes
import com.example.core.ui.base.BaseComposeScreen
import com.example.core.ui.components.ToolbarConfiguration
import com.example.core.ui.theme.SkedulyComposeTheme
import com.example.core.ui.theme.StarColor
import com.example.core.ui.theme.avatarBackgrounds
import com.example.domain.entities.remote.migration.Staff
import com.example.scheduleappointment.R
import kotlinx.coroutines.flow.collectLatest

@Composable
fun ScheduleStaffScreen(
    navController: NavController,
    viewmodel: ScheduleStaffViewmodel = koinViewModel()
) {
    val uiState = viewmodel.state.collectAsStateWithLifecycle()
    LaunchedEffect(viewmodel) {
        viewmodel.branchSideEffects.collectLatest { effect ->
            when (effect) {
                is ScheduleStaffEffects.GoToDetailStaffScreen -> {
                    navController.navigate(ScheduleNavigationRoutes.DetailStaffRoute)
                }

                is ScheduleStaffEffects.GoToScheduleService -> {
                    navController.navigate(ScheduleNavigationRoutes.ServicesRoute)
                }
            }
        }
    }
    BaseComposeScreen(
        navController = navController,
        toolbarConfiguration = ToolbarConfiguration(title = stringResource(R.string.agendar_staff))
    ) {
        ScheduleStaffScreenContent(
            uiState = uiState.value,
            onEvents = { event ->
                viewmodel.onEvents(event)
            }
        )
    }
}

@Composable
private fun ScheduleStaffScreenContent(
    modifier: Modifier = Modifier,
    uiState: ScheduleStaffUiState,
    onEvents: (ScheduleStaffEvents) -> Unit
) {
    Column(
        modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(modifier = Modifier.height(16.dp))
        Row(
            modifier =
                Modifier
                    .fillMaxWidth()
                    .padding(start = 16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = uiState.branchName.orEmpty(),
                fontSize = 32.sp,
                style = TextStyle(fontWeight = FontWeight.W900),
                color = MaterialTheme.colorScheme.onBackground
            )
            Spacer(modifier = Modifier.weight(1f))
            Text(
                modifier = Modifier.padding(end = 16.dp),
                text = stringResource(R.string.total_stylists, uiState.staffs.size),
                fontSize = 24.sp,
                color = MaterialTheme.colorScheme.onBackground
            )
        }
        Spacer(modifier = Modifier.height(32.dp))
        SurpriseMeButton(
            onClick = {
                onEvents(ScheduleStaffEvents.OnRandomStaff)
            }
        )
        Spacer(modifier = Modifier.height(16.dp))
        Spacer(modifier = Modifier.height(32.dp))
        ListStaffs(
            listOfStaffs = uiState.staffs,
            onEvents = onEvents
        )
    }
}

@Composable
private fun ListStaffs(
    listOfStaffs: List<Staff>,
    onEvents: (ScheduleStaffEvents) -> Unit
) {
    Card(
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
    ) {
        LazyVerticalGrid(
            modifier = Modifier.padding(8.dp),
            columns = GridCells.Fixed(2),
            horizontalArrangement = Arrangement.spacedBy(10.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            items(listOfStaffs) { myStaff ->
                StaffCard(
                    staff = myStaff,
                    colorIndex = listOfStaffs.indexOf(myStaff) % avatarBackgrounds.size,
                    onDetailClick = {
                        onEvents(ScheduleStaffEvents.ClickOnImageStaff(myStaff))
                    },
                    onSelectClick = {
                        onEvents(ScheduleStaffEvents.ClickOnStaff(myStaff))
                    }
                )
            }
        }
    }
}

@Composable
private fun StaffCard(
    staff: Staff,
    colorIndex: Int,
    onDetailClick: () -> Unit,
    onSelectClick: () -> Unit
) {
    val (bgColor, initialsColor) = avatarBackgrounds[colorIndex]

    Surface(
        shape = RoundedCornerShape(16.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(0.5.dp, MaterialTheme.colorScheme.outline)
    ) {
        Column {
            Box(
                modifier =
                    Modifier
                        .fillMaxWidth()
                        .height(90.dp)
                        .background(bgColor),
                contentAlignment = Alignment.Center
            ) {
                StaffInitialsAvatar(
                    initialsColor = initialsColor,
                    staffInitial = staff.initials
                )

                DetailText(onDetailClick = onDetailClick)
            }
            Column(
                modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Text(
                    text = staff.name ?: "",
                    fontSize = 13.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = MaterialTheme.colorScheme.onSurface,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(3.dp)
                ) {
                    Icon(
                        painter = painterResource(id = R.drawable.ic_baseline_list_24),
                        contentDescription = null,
                        tint = StarColor,
                        modifier = Modifier.size(13.dp)
                    )
                    Text(
                        text = staff.rating.toString(),
                        fontSize = 12.sp,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }

                ButtonSelect(onSelectClick = onSelectClick)
            }
        }
    }
}

@Composable
private fun StaffInitialsAvatar(
    initialsColor: Color,
    staffInitial: String
) {
    Box(
        modifier =
            Modifier
                .size(52.dp)
                .clip(CircleShape)
                .background(initialsColor),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = staffInitial,
            fontSize = 18.sp,
            fontWeight = FontWeight.SemiBold,
            color = Color.White
        )
    }
}

@Composable
private fun BoxScope.DetailText(onDetailClick: () -> Unit) {
    Surface(
        onClick = onDetailClick,
        shape = RoundedCornerShape(6.dp),
        color = MaterialTheme.colorScheme.surface.copy(alpha = 0.9f),
        border = BorderStroke(0.5.dp, MaterialTheme.colorScheme.outline),
        modifier =
            Modifier
                .align(Alignment.TopEnd)
                .padding(8.dp)
    ) {
        Text(
            text = stringResource(R.string.detail),
            fontSize = 11.sp,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
        )
    }
}

@Composable
private fun ButtonSelect(onSelectClick: () -> Unit) {
    Button(
        onClick = onSelectClick,
        modifier =
            Modifier
                .fillMaxWidth()
                .height(32.dp),
        shape = RoundedCornerShape(8.dp),
        colors =
            ButtonDefaults.buttonColors(
                containerColor = MaterialTheme.colorScheme.primaryContainer,
                contentColor = MaterialTheme.colorScheme.onPrimaryContainer
            ),
        contentPadding = PaddingValues(0.dp),
        border = BorderStroke(0.5.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.3f))
    ) {
        Text(
            text = stringResource(R.string.select),
            fontSize = 12.sp,
            fontWeight = FontWeight.Medium
        )
    }
}

@Composable
private fun SurpriseMeButton(onClick: () -> Unit) {
    Surface(
        onClick = onClick,
        shape = RoundedCornerShape(14.dp),
        color = MaterialTheme.colorScheme.surface,
        modifier =
            Modifier
                .fillMaxWidth()
                .padding(all = 8.dp)
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 14.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Box(
                modifier =
                    Modifier
                        .size(36.dp)
                        .clip(RoundedCornerShape(10.dp))
                        .background(MaterialTheme.colorScheme.surfaceVariant),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    painter = painterResource(id = R.drawable.ic_baseline_list_24),
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.size(18.dp)
                )
            }
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = stringResource(R.string.surprise_me),
                    fontSize = 14.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Text(
                    text = stringResource(R.string.pick_random_stylist),
                    fontSize = 12.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            Icon(
                painter = painterResource(id = R.drawable.ic_baseline_list_24),
                contentDescription = null,
                tint = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.size(18.dp)
            )
        }
    }
}

@Composable
@Preview(name = "Light Mode", showBackground = true)
@Preview(name = "Dark Mode", showBackground = true, uiMode = Configuration.UI_MODE_NIGHT_YES)
private fun ScheduleStaffScreenContentPreview() {
    SkedulyComposeTheme {
        ScheduleStaffScreenContent(
            uiState =
                ScheduleStaffUiState(
                    staffs = Staff.mockStaffList(),
                    branchName = "Zacatecas"
                ),
            onEvents = {}
        )
    }
}
