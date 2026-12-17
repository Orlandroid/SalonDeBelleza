package com.example.info.products.detalleproducto

import android.content.res.Configuration
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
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
import com.example.core.util.toCurrencyString
import com.example.domain.Product
import com.example.info.R
import com.example.model.state.models.Currency
import com.example.model.state.models.ProductSource
import com.gowtham.ratingbar.RatingBar
import com.gowtham.ratingbar.RatingBarStyle

@Composable
fun DetailProductScreen(
    navController: NavController,
    productId: Int,
    source: ProductSource,
    productDetailViewModel: DetailProductViewModel =
        hiltViewModel(
            creationCallback = { factory: ProductDetailViewModelFactory ->
                factory.create(
                    source = source,
                    productId = productId
                )
            }
        )
) {
    val uiState = productDetailViewModel.state.collectAsStateWithLifecycle()
    when (uiState.value) {
        is BaseScreenState.OnError -> {
            BaseErrorScreen()
        }

        BaseScreenState.OnLoading -> {
            ProgressDialog()
        }

        is BaseScreenState.OnContent -> {
            BaseComposeScreen(
                navController = navController,
                toolbarConfiguration = ToolbarConfiguration(title = stringResource(R.string.detail_product))
            ) {
                uiState.value.getContentOrNull()?.let { state ->
                    DetailProductScreenContent(product = state.product)
                }
            }
        }
    }
}

@Composable
private fun DetailProductScreenContent(
    modifier: Modifier = Modifier,
    product: Product
) {
    var rating: Float by remember { mutableFloatStateOf(product.rating?.toFloat() ?: 0f) }

    Column(
        modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Card(
            modifier =
                Modifier
                    .padding(16.dp)
                    .fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.fillMaxWidth()
            ) {
                Spacer(modifier = Modifier.height(16.dp))
                AsyncImage(
                    model = product.image,
                    contentDescription = null,
                    modifier = Modifier.align(Alignment.CenterHorizontally)
                )
                Spacer(modifier = Modifier.height(16.dp))
                DText(
                    text = product.title,
                    fontWeight = FontWeight.Bold,
                    style = MaterialTheme.typography.bodyMedium
                )
                Spacer(modifier = Modifier.height(8.dp))
                RatingBar(value = rating, style = RatingBarStyle.Fill(), onValueChange = {
                    rating = it
                }, onRatingChanged = {
                })
                Spacer(modifier = Modifier.height(8.dp))
                val price = product.price.toCurrencyString(Currency.USD)
                DText(text = price, style = MaterialTheme.typography.titleLarge)
                Spacer(modifier = Modifier.height(8.dp))
                DText(
                    text = product.description,
                    modifier = Modifier.padding(horizontal = 8.dp),
                    style = MaterialTheme.typography.titleLarge
                )
                Spacer(modifier = Modifier.height(16.dp))
            }
        }
    }
}

@Composable
fun DText(
    modifier: Modifier = Modifier,
    text: String,
    fontWeight: FontWeight? = null,
    style: TextStyle
) {
    Text(
        text = text,
        fontSize = 24.sp,
        fontWeight = fontWeight,
        color = MaterialTheme.colorScheme.onSurface,
        modifier =
            modifier
                .padding(bottom = 16.dp)
                .fillMaxWidth()
                .verticalScroll(rememberScrollState()),
        textAlign = TextAlign.Center,
        style = style
    )
}

@Composable
@Preview(name = "Light Mode", showBackground = true)
@Preview(name = "Dark Mode", showBackground = true, uiMode = Configuration.UI_MODE_NIGHT_YES)
fun DetailProductScreenContentPreview() {
    SkedulyComposeTheme {
        DetailProductScreenContent(product = Product.dummyProduct())
    }
}
