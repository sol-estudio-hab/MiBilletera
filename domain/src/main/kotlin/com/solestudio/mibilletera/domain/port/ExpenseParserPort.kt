package com.solestudio.mibilletera.domain.port

import com.solestudio.mibilletera.domain.common.Result
import com.solestudio.mibilletera.domain.model.Money
import java.time.LocalDate

/**
 * Parses a natural-language Spanish utterance (already transcribed to text)
 * into the fields needed to register an expense. Implemented by
 * `infrastructure/nlp/SpanishExpenseParser` (TODO(fase-2): real parsing
 * logic for spelled-out numbers, relative dates, category keywords).
 */
interface ExpenseParserPort {
    suspend fun parse(text: String): Result<ParsedExpense>
}

/**
 * Output of parsing, before the subcategory has been resolved to a known
 * [com.solestudio.mibilletera.domain.model.Subcategory] id.
 */
data class ParsedExpense(
    val amount: Money,
    val subcategoryName: String,
    val date: LocalDate,
    val note: String? = null,
)
