package com.solestudio.mibilletera.infrastructure.nlp

import com.solestudio.mibilletera.domain.common.Result
import com.solestudio.mibilletera.domain.port.ExpenseParserPort
import com.solestudio.mibilletera.domain.port.ParsedExpense
import javax.inject.Inject

/**
 * [ExpenseParserPort] for Spanish utterances such as "veinte mil mercado" or
 * "cincuenta mil gasolina ayer". TODO(fase-2): implement spelled-out number
 * parsing, relative date resolution ("ayer", "primero de julio") and
 * subcategory keyword extraction.
 */
class SpanishExpenseParser @Inject constructor() : ExpenseParserPort {
    override suspend fun parse(text: String): Result<ParsedExpense> {
        TODO("fase-2: implement Spanish natural language expense parsing")
    }
}
