package com.example.branches.branches
import org.koin.androidx.compose.koinViewModel

import android.content.res.Configuration
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.koin.androidx.compose.koinViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import com.example.branches.R
import com.example.core.navigation.info.InfoNavigationRoutes
import com.example.core.navigation.schedule.ScheduleNavigationRoutes
import com.example.core.ui.base.BaseComposeScreen
import com.example.core.ui.base.BaseScreenState
import com.example.core.ui.base.LongSpacer
import com.example.core.ui.base.Orientation
import com.example.core.ui.base.getContentOrNull
import com.example.core.ui.components.BaseErrorScreen
import com.example.core.ui.components.TextWithArrowConfig
import com.example.core.ui.components.ToolbarConfiguration
import com.example.core.ui.components.skeletons.BranchesScreenSkeletons
import com.example.core.ui.theme.BackgroundListsMainFlow
import com.example.core.ui.theme.GreenOpen
import com.example.core.ui.theme.RedClosed
import com.example.core.ui.theme.SkedulyComposeTheme

@Composable
fun BranchesScreen(
    navController: NavController,
    branchViewModel: BranchViewModel = koinViewModel()
) {
    val uiState by branchViewModel.state.collectAsStateWithLifecycle()
    LaunchedEffect(branchViewModel) {
        branchViewModel.effects.collect { effect ->
            when (effect) {
                BranchesEffects.GoToScheduleStaff -> {
                    navController.navigate(ScheduleNavigationRoutes.ScheduleStaffRoute)
                }

                BranchesEffects.GotoBranchInfo -> {
                    navController.navigate(InfoNavigationRoutes.BranchInfoRoute)
                }
            }
        }
    }
    when (uiState) {
        BaseScreenState.OnLoading -> {
            BranchesScreenSkeletons()
        }

        is BaseScreenState.OnContent -> {
            uiState.getContentOrNull()?.let { state ->
                BaseComposeScreen(
                    toolbarConfiguration = ToolbarConfiguration(title = stringResource(R.string.agendar_sucursal)),
                    navController = navController
                ) {
                    BranchesScreenContent(
                        modifier = Modifier,
                        branches = state.toBranchList(),
                        clickOnBranch = { branchId ->
                            branchViewModel.onBranchSelected(branchId = branchId)
                        }
                    )
                }
            }
        }

        is BaseScreenState.OnError -> {
            BaseErrorScreen()
        }
    }
}

@Composable
private fun BranchesScreenContent(
    modifier: Modifier = Modifier,
    branches: List<Branch>,
    clickOnBranch: (branchId: String) -> Unit
) {
    Column(
        modifier =
            modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background),
        verticalArrangement = Arrangement.Bottom
    ) {
        Row(
            modifier =
                Modifier
                    .fillMaxWidth()
                    .padding(bottom = 16.dp, top = 16.dp)
        ) {
            Text(
                modifier = Modifier.padding(start = 16.dp),
                text = stringResource(R.string.avalible_locations),
                fontSize = 20.sp,
                color = MaterialTheme.colorScheme.primary
            )
            Spacer(modifier = Modifier.weight(1f))
            Text(
                modifier = Modifier.padding(end = 16.dp),
                text = "${branches.size} Branches",
                fontSize = 20.sp,
                color = MaterialTheme.colorScheme.primary
            )
        }
        Branches(
            branches = branches,
            currentBranch = { branchId ->
                clickOnBranch(branchId)
            }
        )
        LongSpacer(orientation = Orientation.VERTICAL)
    }
}

@Composable
private fun Branches(
    branches: List<Branch>,
    currentBranch: (branchId: String) -> Unit
) {
    LazyColumn {
        items(items = branches, key = { it.id }) { branch ->
            BranchItem(
                config =
                    TextWithArrowConfig(
                        text = branch.name,
                        clickOnItem = {
                            currentBranch(branch.id)
                        }
                    ),
                isOpen = branch.isOpen
            )
        }
    }
}

@Composable
private fun OpenBadge(isOpen: Boolean) {
    Surface(
        shape = RoundedCornerShape(6.dp),
        color = if (isOpen) GreenOpen.copy(alpha = 0.12f) else RedClosed.copy(alpha = 0.12f)
    ) {
        Text(
            text = if (isOpen) stringResource(R.string.open) else stringResource(R.string.closed),
            fontSize = 11.sp,
            fontWeight = FontWeight.SemiBold,
            color = if (isOpen) GreenOpen else RedClosed,
            modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
        )
    }
}

@Composable
private fun BranchItem(
    config: TextWithArrowConfig,
    isOpen: Boolean
) {
    Card(
        colors = CardDefaults.cardColors(containerColor = BackgroundListsMainFlow),
        elevation = CardDefaults.cardElevation(config.cardElevation),
        shape = RoundedCornerShape(config.cornerSize),
        modifier =
            Modifier
                .fillMaxWidth()
                .padding(8.dp),
        border =
            BorderStroke(
                width = 1.dp,
                color = Color.Black
            ),
        onClick = {
            config.clickOnItem.invoke()
        }
    ) {
        Column(
            modifier =
                Modifier
                    .fillMaxWidth()
                    .padding(vertical = config.verticalPadding),
            verticalArrangement = Arrangement.Center
        ) {
            Row(
                modifier = Modifier,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Spacer(modifier = Modifier.width(16.dp))
                Text(
                    text = config.text,
                    fontSize = config.fontSize,
                    fontWeight = FontWeight.SemiBold,
                    color = MaterialTheme.colorScheme.primary
                )
                Spacer(modifier = Modifier.weight(1f))
                Icon(
                    modifier = Modifier.padding(end = 16.dp),
                    painter = painterResource(id = R.drawable.ic_baseline_arrow_forward_24),
                    contentDescription = null,
                    tint = Color.Black
                )
            }
            Row(
                modifier =
                    Modifier
                        .fillMaxWidth()
                        .padding(start = 8.dp, top = 8.dp)
            ) {
                Text(
                    modifier = Modifier.padding(start = 16.dp),
                    text = stringResource(R.string.main_street),
                    fontSize = 16.sp,
                    color = MaterialTheme.colorScheme.primary
                )
                Spacer(modifier = Modifier.width(16.dp))
                OpenBadge(isOpen = isOpen)
            }
        }
    }
}

@Composable
@Preview(name = "Light Mode", showBackground = true)
@Preview(name = "Dark Mode", showBackground = true, uiMode = Configuration.UI_MODE_NIGHT_YES)
private fun BranchesScreenContentPreview() {
    val branch = Branch(id = "", name = "Sucursal 1", isOpen = true)
    SkedulyComposeTheme {
        BranchesScreenContent(
            modifier = Modifier,
            branches =
                listOf(
                    branch,
                    branch.copy(id = "2"),
                    branch.copy(id = "3"),
                    branch.copy(id = "4", isOpen = false),
                    branch.copy(id = "5")
                ),
            clickOnBranch = {}
        )
    }
}
