package com.musaan0129.peakfit.ui.screen.app

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseUser
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class AppViewModel : ViewModel() {
    private val firebaseAuth = FirebaseAuth.getInstance()

    private val _userFlow = MutableStateFlow<FirebaseUser?>(firebaseAuth.currentUser)
    val userFlow = _userFlow.asStateFlow()

    init {
        // pantau perubahan login/logout
        firebaseAuth.addAuthStateListener { auth ->
            viewModelScope.launch {
                _userFlow.emit(auth.currentUser)
            }
        }
    }

    fun signOut() {
        firebaseAuth.signOut()
    }
}
