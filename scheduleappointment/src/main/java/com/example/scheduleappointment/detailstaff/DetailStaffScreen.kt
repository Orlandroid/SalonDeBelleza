package com.example.scheduleappointment.detailstaff
import org.koin.androidx.compose.koinViewModel

import android.content.res.Configuration
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.koin.androidx.compose.koinViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import coil.compose.AsyncImage
import com.example.core.ui.base.BaseComposeScreen
import com.example.core.ui.components.ToolbarConfiguration
import com.example.core.ui.theme.SkedulyComposeTheme
import com.example.core.util.formatDate
import com.example.domain.entities.Review
import com.example.domain.entities.StaffRatingSummary
import com.example.domain.entities.remote.migration.Staff
import com.example.scheduleappointment.R
import com.gowtham.ratingbar.RatingBar
import com.gowtham.ratingbar.RatingBarStyle

@Composable
fun DetailStaffScreen(
    navController: NavController,
    viewModel: DetailStaffViewModel = koinViewModel()
) {
    val uiState by viewModel.state.collectAsStateWithLifecycle()
    BaseComposeScreen(
        navController = navController,
        toolbarConfiguration = ToolbarConfiguration(title = stringResource(R.string.detail_staff))
    ) {
        uiState.currentStaff?.let { currentStaff ->
            DetailStaffScreenContent(
                staff = currentStaff,
                ratingSummary = uiState.ratingSummary
            )
        }
    }
}

@Composable
private fun DetailStaffScreenContent(
    modifier: Modifier = Modifier,
    staff: Staff,
    ratingSummary: StaffRatingSummary
) {
    LazyColumn(
        modifier =
            modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background),
        horizontalAlignment = Alignment.CenterHorizontally,
        contentPadding = PaddingValues(bottom = 32.dp)
    ) {
        item {
            Spacer(modifier = Modifier.height(24.dp))
            AsyncImage(
                model = staff.image_url,
                contentDescription = "Staff image",
                modifier =
                    Modifier
                        .size(150.dp)
                        .clip(CircleShape)
                        .background(MaterialTheme.colorScheme.surfaceVariant)
            )

            Text(
                modifier = Modifier.padding(top = 24.dp),
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold,
                text = staff.name.orEmpty(),
                color = MaterialTheme.colorScheme.onBackground
            )

            StaffRatingHeader(ratingSummary)

            Spacer(modifier = Modifier.height(24.dp))
        }

        if (ratingSummary.recentComments.isNotEmpty()) {
            recentComments(recentComments = ratingSummary.recentComments)
        } else {
            item {
                Text(
                    text = stringResource(R.string.no_reviews_yet),
                    modifier = Modifier.padding(top = 32.dp),
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    style = MaterialTheme.typography.bodyMedium
                )
            }
        }
    }
}

private fun LazyListScope.recentComments(recentComments: List<Review>) {
    item {
        Text(
            text = stringResource(R.string.recent_feedback),
            modifier =
                Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 24.dp, vertical = 8.dp),
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onBackground
        )
    }

    items(recentComments) { review ->
        ReviewItem(review)
    }
}

@Composable
private fun StaffRatingHeader(summary: StaffRatingSummary) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.padding(top = 16.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            RatingBar(
                value = summary.averageRating.toFloat(),
                style = RatingBarStyle.Fill(),
                onValueChange = {},
                onRatingChanged = {},
                size = 24.dp
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = "%.1f".format(summary.averageRating),
                fontWeight = FontWeight.Bold,
                fontSize = 20.sp,
                color = MaterialTheme.colorScheme.onBackground
            )
        }
        Text(
            text = stringResource(R.string.total_reviews, summary.totalReviews),
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            style = MaterialTheme.typography.labelMedium
        )
    }
}

@Composable
private fun ReviewItem(review: Review) {
    Card(
        modifier =
            Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp, vertical = 8.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = review.userName,
                    fontWeight = FontWeight.Bold,
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Text(
                    text = formatDate(review.createdAt),
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    style = MaterialTheme.typography.labelSmall
                )
            }

            RatingBar(
                value = review.rating.toFloat(),
                style = RatingBarStyle.Fill(),
                onValueChange = {},
                onRatingChanged = {},
                size = 14.dp
            )

            if (review.comment.isNotEmpty()) {
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = review.comment,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}

@Composable
@Preview(name = "Light Mode", showBackground = true)
@Preview(name = "Dark Mode", showBackground = true, uiMode = Configuration.UI_MODE_NIGHT_YES)
private fun DetailStaffScreenPreview() {
    SkedulyComposeTheme {
        DetailStaffScreenContent(
            staff = Staff.mockStaff(),
            ratingSummary = StaffRatingSummary(4.5, 12, listOf())
        )
    }
}
