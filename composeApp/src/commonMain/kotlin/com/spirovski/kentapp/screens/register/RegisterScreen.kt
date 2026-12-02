package com.spirovski.kentapp.screens.register

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.spirovski.kentapp.components.KentTextField
import com.spirovski.kentapp.components.KentTopAppBar
import com.spirovski.kentapp.navigation.Routes
import com.spirovski.kentapp.navigation.navigateAndClear
import com.spirovski.kentapp.navigation.navigateBack
import kentapp.composeapp.generated.resources.Res
import kentapp.composeapp.generated.resources.fitness_logo
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun RegisterScreen() {
    val viewModel = koinViewModel<RegisterViewModel>()
    val state by viewModel.state.collectAsStateWithLifecycle()

    var firstName by remember { mutableStateOf("") }
    var lastName by remember { mutableStateOf("") }
    var mobileNumber by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var repeatPassword by remember { mutableStateOf("") }

    LaunchedEffect(state.success) {
        if (state.success) navigateAndClear(Routes.Workout(showWelcomeSnackbar = true))
    }

    Scaffold(
        topBar = { KentTopAppBar(logo = Res.drawable.fitness_logo) },
        containerColor = Color.White
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .imePadding()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 28.dp, vertical = 24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(
                text = "Create your account",
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = "Track your meals, workouts and goals",
                style = MaterialTheme.typography.bodyMedium,
                color = Color.Gray
            )

            Spacer(modifier = Modifier.height(8.dp))

            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                KentTextField(
                    value = firstName, onValueChange = { firstName = it },
                    label = "First name", modifier = Modifier.weight(1f)
                )
                KentTextField(
                    value = lastName, onValueChange = { lastName = it },
                    label = "Last name", modifier = Modifier.weight(1f)
                )
            }
            KentTextField(
                value = mobileNumber, onValueChange = { mobileNumber = it },
                label = "Mobile number", leadingIcon = Icons.Default.Phone,
                keyboardType = KeyboardType.Phone, modifier = Modifier.fillMaxWidth()
            )
            KentTextField(
                value = email, onValueChange = { email = it },
                label = "Email", leadingIcon = Icons.Default.Email,
                keyboardType = KeyboardType.Email, modifier = Modifier.fillMaxWidth()
            )
            KentTextField(
                value = password, onValueChange = { password = it },
                label = "Password", leadingIcon = Icons.Default.Lock,
                keyboardType = KeyboardType.Password, isPassword = true,
                modifier = Modifier.fillMaxWidth()
            )
            Text(
                text = "At least 8 characters, not only numbers",
                style = MaterialTheme.typography.bodySmall,
                color = Color.Gray,
                modifier = Modifier.fillMaxWidth().padding(start = 4.dp)
            )
            KentTextField(
                value = repeatPassword, onValueChange = { repeatPassword = it },
                label = "Repeat password", leadingIcon = Icons.Default.Lock,
                keyboardType = KeyboardType.Password, imeAction = ImeAction.Done,
                isPassword = true, modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(8.dp))

            Button(
                onClick = {
                    viewModel.register(firstName, lastName, mobileNumber, email, password, repeatPassword)
                },
                enabled = !state.isLoading,
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier.fillMaxWidth().height(50.dp)
            ) {
                if (state.isLoading) {
                    CircularProgressIndicator(
                        modifier = Modifier.size(22.dp),
                        strokeWidth = 2.dp,
                        color = Color.White
                    )
                } else {
                    Text("Create Account")
                }
            }

            Row(verticalAlignment = Alignment.CenterVertically) {
                Text("Already have an account?", color = Color.Gray)
                TextButton(onClick = { navigateBack() }) {
                    Text("Log in")
                }
            }
        }

        state.error?.let { message ->
            AlertDialog(
                onDismissRequest = viewModel::clearError,
                title = { Text("Couldn't create account") },
                text = { Text(message) },
                confirmButton = { TextButton(onClick = viewModel::clearError) { Text("OK") } }
            )
        }
    }
}