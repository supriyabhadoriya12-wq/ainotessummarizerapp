package com.example.ainotessummarizerapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.graphics.*
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.*
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import androidx.navigation.compose.*

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {

            MaterialTheme {

                val navController = rememberNavController()

                NavHost(navController = navController, startDestination = "home") {

                    composable("home") { HomeScreen(navController) }
                    composable("summary") { SummaryScreen() }
                    composable("chat") { ChatScreen() }

                }
            }
        }
    }
}

@Composable
fun HomeScreen(navController: NavController) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    listOf(Color(0xFF6A5AE0), Color(0xFF9F86FF))
                )
            )
            .padding(20.dp)
    ) {

        Text(
            text = "AI Study Assistant",
            fontSize = 30.sp,
            fontWeight = FontWeight.Bold,
            color = Color.White
        )

        Spacer(modifier = Modifier.height(30.dp))

        FeatureCard("Summarize Notes") {
            navController.navigate("summary")
        }

        FeatureCard("Ask AI Doubt") {
            navController.navigate("chat")
        }
    }
}

@Composable
fun FeatureCard(title: String, onClick: () -> Unit) {

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 10.dp)
            .clickable { onClick() },
        shape = RoundedCornerShape(20.dp),
        elevation = CardDefaults.cardElevation(10.dp)
    ) {

        Text(
            text = title,
            modifier = Modifier.padding(24.dp),
            fontSize = 20.sp
        )
    }
}

class MainViewModel : ViewModel() {

    var summary by mutableStateOf("")
    var answer by mutableStateOf("")

    fun summarize(text: String) {
        summary = "AI Summary of: $text"
    }

    fun askAI(q: String) {
        answer = "AI Answer for: $q"
    }
}

@Composable
fun SummaryScreen(vm: MainViewModel = viewModel()) {

    var text by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        OutlinedTextField(
            value = text,
            onValueChange = { text = it },
            label = { Text("Enter Notes") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = { vm.summarize(text) },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Generate Summary")
        }

        Spacer(modifier = Modifier.height(20.dp))

        Text(vm.summary)
    }
}

@Composable
fun ChatScreen(vm: MainViewModel = viewModel()) {

    var q by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        OutlinedTextField(
            value = q,
            onValueChange = { q = it },
            label = { Text("Ask Question") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = { vm.askAI(q) },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Ask AI")
        }

        Spacer(modifier = Modifier.height(20.dp))

        Text(vm.answer)
    }
}