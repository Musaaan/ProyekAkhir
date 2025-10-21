package com.musaan0129.peakfit.ui.screen.app

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.musaan0129.peakfit.util.AppUtil

class AppViewModel : ViewModel() {
    val userFlow = AppUtil.getUserFlow(viewModelScope)
}