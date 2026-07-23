package com.solestudio.mibilletera.core.designsystem.component

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import java.text.NumberFormat
import java.util.Locale

/**
 * Formats a whole-currency-unit amount using the Colombian peso locale
 * (e.g. 20000 -> "$ 20.000"). Shared by dashboard, history and capture
 * confirmation screens so amount formatting stays consistent.
 */
@Composable
fun MoneyText(amount: Long, modifier: Modifier = Modifier) {
    val formatter = remember(amount) {
        NumberFormat.getCurrencyInstance(Locale.Builder().setLanguage("es").setRegion("CO").build())
    }
    Text(
        text = formatter.format(amount),
        style = MaterialTheme.typography.bodyLarge,
        modifier = modifier,
    )
}
