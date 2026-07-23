package com.solestudio.mibilletera.domain.usecase

import com.solestudio.mibilletera.domain.common.Result
import com.solestudio.mibilletera.domain.model.Expense
import com.solestudio.mibilletera.domain.port.ExpenseParserPort
import com.solestudio.mibilletera.domain.port.ExpenseRepository
import com.solestudio.mibilletera.domain.port.SpeechToTextPort

/**
 * Orchestrates the full capture flow: listen -> transcribe -> parse ->
 * classify -> validate -> persist. TODO(fase-2): implement the pipeline;
 * this milestone only wires the dependencies.
 */
class RegisterExpenseUseCase(
    private val speechToTextPort: SpeechToTextPort,
    private val expenseParserPort: ExpenseParserPort,
    private val classifySubcategoryUseCase: ClassifySubcategoryUseCase,
    private val expenseRepository: ExpenseRepository,
) {
    suspend operator fun invoke(): Result<Expense> {
        TODO("fase-2: implement voice capture -> parse -> classify -> save pipeline")
    }
}
