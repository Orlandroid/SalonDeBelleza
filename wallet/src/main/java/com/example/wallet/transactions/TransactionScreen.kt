package com.example.wallet.transactions
import org.koin.androidx.compose.koinViewModel

import android.content.res.Configuration
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ShoppingBag
import androidx.compose.material.icons.filled.SwapHoriz
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import org.koin.androidx.compose.koinViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import com.example.core.navigation.wallet.WalletNavigationRoutes
import com.example.core.ui.base.BaseComposeScreen
import com.example.core.ui.base.BaseScreenState
import com.example.core.ui.base.getContentOrNull
import com.example.core.ui.components.BaseErrorScreen
import com.example.core.ui.components.ToolbarConfiguration
import com.example.core.ui.theme.SkedulyComposeTheme
import com.example.core.util.formatTransactionDate
import com.example.core.util.toCurrencyString
import com.example.domain.transaction.Transaction
import com.example.model.state.models.Currency
import com.example.model.state.models.TransactionType
import com.example.wallet.R
import com.example.wallet.components.TransactionsScreenSkeleton

@Composable
fun TransactionsScreen(
    navController: NavController,
    viewModel: TransactionViewmodel = koinViewModel()
) {
    val viewState by viewModel.state.collectAsStateWithLifecycle()
    when (viewState) {
        BaseScreenState.OnLoading -> {
            TransactionsScreenSkeleton()
        }

        is BaseScreenState.OnContent -> {
            viewState.getContentOrNull()?.let { state ->
                BaseComposeScreen(
                    toolbarConfiguration = ToolbarConfiguration(title = stringResource(R.string.transactions)),
                    navController = navController
                ) {
                    TransactionsScreenContent(
                        transactions = state.transactions,
                        onClick = { transactionId ->
                            navController.navigate(
                                WalletNavigationRoutes.TransactionDetail(
                                    transactionId = transactionId
                                )
                            )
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
private fun TransactionsScreenContent(
    modifier: Modifier = Modifier,
    transactions: List<Transaction>,
    onClick: (transactionId: String) -> Unit
) {
    if (transactions.isEmpty()) {
        EmptyTransactions(
            modifier =
                modifier
                    .fillMaxSize()
                    .background(MaterialTheme.colorScheme.background)
        )
        return
    }

    LazyColumn(
        modifier =
            modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background)
                .padding(vertical = 8.dp)
    ) {
        items(
            items = transactions,
            key = { it.id }
        ) { transaction ->
            ItemTransaction(
                transaction = transaction,
                onClick = { onClick.invoke(transaction.id) }
            )
        }
    }
}

@Composable
private fun ItemTransaction(
    transaction: Transaction,
    onClick: () -> Unit
) {
    val noDateText = stringResource(R.string.no_date)
    Card(
        modifier =
            Modifier
                .fillMaxWidth()
                .padding(horizontal = 8.dp, vertical = 4.dp),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        onClick = onClick
    ) {
        Row(
            modifier =
                Modifier
                    .fillMaxWidth()
                    .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            TransactionIcon(type = transaction.transactionType)

            Spacer(modifier = Modifier.width(12.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text =
                        transaction.description.ifBlank {
                            transactionTypeLabel(transaction.transactionType)
                        },
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = formatTransactionDate(transaction.createdAt, noDateText),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            Spacer(modifier = Modifier.width(8.dp))

            Text(
                text = transaction.amount.toCurrencyString(Currency.USD),
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onSurface
            )
        }
    }
}

@Composable
private fun TransactionIcon(type: TransactionType) {
    Box(
        modifier =
            Modifier
                .size(40.dp)
                .background(color = MaterialTheme.colorScheme.surfaceVariant, shape = CircleShape),
        contentAlignment = Alignment.Center
    ) {
        val icon =
            when (type) {
                TransactionType.MARKETPLACE_PURCHASE -> Icons.Default.ShoppingBag
                else -> Icons.Default.SwapHoriz
            }
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.size(20.dp)
        )
    }
}

@Composable
private fun transactionTypeLabel(type: TransactionType): String =
    when (type) {
        TransactionType.MARKETPLACE_PURCHASE -> stringResource(R.string.type_marketplace_purchase)
        else -> stringResource(R.string.type_transaction)
    }

@Composable
private fun EmptyTransactions(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Icon(
            imageVector = Icons.Default.SwapHoriz,
            contentDescription = null,
            tint = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.size(64.dp)
        )
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = stringResource(R.string.not_transactions),
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onBackground
        )
    }
}

@Composable
@Preview(name = "Light Mode", showBackground = true, showSystemUi = true)
@Preview(name = "Dark Mode", showBackground = true, uiMode = Configuration.UI_MODE_NIGHT_YES)
private fun TransactionsScreenContentPreview() {
    SkedulyComposeTheme {
        TransactionsScreenContent(
            transactions =
                listOf(
                    Transaction(),
                    Transaction()
                ),
            onClick = {}
        )
    }
}

@Composable
@Preview(name = "Light Mode", showBackground = true)
@Preview(name = "Dark Mode", showBackground = true, uiMode = Configuration.UI_MODE_NIGHT_YES)
private fun TransactionsScreenContentEmptyPreview() {
    SkedulyComposeTheme {
        TransactionsScreenContent(transactions = emptyList(), onClick = {})
    }
}
