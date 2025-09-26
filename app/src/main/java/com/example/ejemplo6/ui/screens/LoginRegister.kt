package com.example.ejemplo6.ui.screens


import androidx.compose.foundation.layout.*
import androidx.compose.material.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import com.example.ejemplo6.AuthState
import com.example.ejemplo6.AuthViewModel


@Composable
fun LoginScreen(authViewModel: AuthViewModel, onLoginSuccess: (String)->Unit, onRegisterClick: ()->Unit){
    val state by authViewModel.state.collectAsState()
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }


    LaunchedEffect(state){ if (state is AuthState.Success) onLoginSuccess((state as AuthState.Success).uid) }


    Column(modifier = Modifier.fillMaxSize().padding(16.dp), verticalArrangement = Arrangement.Center, horizontalAlignment = Alignment.CenterHorizontally){
        Text("Login", style = MaterialTheme.typography.h5)
        OutlinedTextField(value = email, onValueChange = { email = it }, label = { Text("Email") }, modifier = Modifier.fillMaxWidth())
        Spacer(Modifier.height(8.dp))
        OutlinedTextField(value = password, onValueChange = { password = it }, label = { Text("Password") }, visualTransformation = PasswordVisualTransformation(), modifier = Modifier.fillMaxWidth())
        Spacer(Modifier.height(12.dp))
        Button(onClick = { authViewModel.login(email, password) }, modifier = Modifier.fillMaxWidth()) { Text("Iniciar sesión") }
        TextButton(onClick = onRegisterClick){ Text("Crear cuenta") }
        if (state is AuthState.Error) Text((state as AuthState.Error).message, color = MaterialTheme.colors.error)
    }
}


@Composable
fun RegisterScreen(authViewModel: AuthViewModel, onRegisterSuccess: (String)->Unit){
    val state by authViewModel.state.collectAsState()
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }


    LaunchedEffect(state){ if (state is AuthState.Success) onRegisterSuccess((state as AuthState.Success).uid) }


    Column(modifier = Modifier.fillMaxSize().padding(16.dp), verticalArrangement = Arrangement.Center, horizontalAlignment = Alignment.CenterHorizontally){
        Text("Registro", style = MaterialTheme.typography.h5)
        OutlinedTextField(value = email, onValueChange = { email = it }, label = { Text("Email") }, modifier = Modifier.fillMaxWidth())
        Spacer(Modifier.height(8.dp))
        OutlinedTextField(value = password, onValueChange = { password = it }, label = { Text("Password") }, visualTransformation = PasswordVisualTransformation(), modifier = Modifier.fillMaxWidth())
        Spacer(Modifier.height(12.dp))
        Button(onClick = { authViewModel.register(email, password) }, modifier = Modifier.fillMaxWidth()) { Text("Crear cuenta") }
        if (state is AuthState.Error) Text((state as AuthState.Error).message, color = MaterialTheme.colors.error)
    }
}