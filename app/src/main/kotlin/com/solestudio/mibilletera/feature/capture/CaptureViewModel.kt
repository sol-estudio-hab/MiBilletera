package com.solestudio.mibilletera.feature.capture

import androidx.lifecycle.ViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

/**
 * TODO(fase-2): wire RegisterExpenseUseCase and expose capture state
 * (idle/listening/parsing/confirming/error) for the double-tap-power ->
 * listen -> parse -> save flow described in the spec.
 */
@HiltViewModel
class CaptureViewModel @Inject constructor() : ViewModel()
