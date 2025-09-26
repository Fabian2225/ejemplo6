package com.example.ejemplo6

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import com.google.firebase.auth.FirebaseAuth

class AuthViewModel : ViewModel() {
    private val auth: FirebaseAuth = FirebaseAuth.getInstance()

    var email = mutableStateOf("")
    var password = mutableStateOf("")
    var errorMessage = mutableStateOf("")
    var isLoggedIn = mutableStateOf(auth.currentUser != null)

    fun login() {
        if (!isValidEmail(email.value)) {
            errorMessage.value = "Correo inválido"
            return
        }
        if (password.value.length < 6) {
            errorMessage.value = "La contraseña debe tener al menos 6 caracteres"
            return
        }
        auth.signInWithEmailAndPassword(email.value, password.value)
            .addOnCompleteListener { task ->
                if (task.isSuccessful) {
                    isLoggedIn.value = true
                    errorMessage.value = ""
                } else {
                    errorMessage.value = "Error al iniciar sesión"
                }
            }
    }

    fun register() {
        if (!isValidEmail(email.value)) {
            errorMessage.value = "Correo inválido"
            return
        }
        if (password.value.length < 6) {
            errorMessage.value = "La contraseña debe tener al menos 6 caracteres"
            return
        }
        auth.createUserWithEmailAndPassword(email.value, password.value)
            .addOnCompleteListener { task ->
                if (task.isSuccessful) {
                    isLoggedIn.value = true
                    errorMessage.value = ""
                } else {
                    errorMessage.value = "Error al registrarse"
                }
            }
    }

    private fun isValidEmail(email: String): Boolean {
        return android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()
    }

    fun logout() {
        auth.signOut()
        isLoggedIn.value = false
    }
}
