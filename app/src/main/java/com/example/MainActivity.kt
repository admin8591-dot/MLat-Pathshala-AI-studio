package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.text.font.FontWeight
import com.example.data.Lecture
import com.example.data.UserProfile
import com.example.ui.*
import com.example.ui.theme.MyApplicationTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyApplicationTheme {
                var currentUser by remember { mutableStateOf<UserProfile?>(null) }
                var selectedLectureForModal by remember { mutableStateOf<Lecture?>(null) }

                if (currentUser == null) {
                    AuthScreen(onLoginSuccess = { user ->
                        currentUser = user
                    })
                } else {
                    val navController = rememberNavController()
                    val navBackStackEntry by navController.currentBackStackEntryAsState()
                    val currentRoute = navBackStackEntry?.destination?.route

                    Scaffold(
                        modifier = Modifier.fillMaxSize(),
                        bottomBar = {
                            if (currentRoute in listOf("home", "lectures", "pyqs", "notes", "quizzes")) {
                                NavigationBar {
                                    NavigationBarItem(
                                        icon = { Icon(Icons.Default.Home, contentDescription = "Home") },
                                        label = { Text("Home") },
                                        selected = currentRoute == "home",
                                        onClick = { navController.navigate("home") }
                                    )
                                    NavigationBarItem(
                                        icon = { Icon(Icons.Default.VideoLibrary, contentDescription = "Lectures") },
                                        label = { Text("Lectures") },
                                        selected = currentRoute == "lectures",
                                        onClick = { navController.navigate("lectures") }
                                    )
                                    NavigationBarItem(
                                        icon = { Icon(Icons.Default.Assignment, contentDescription = "PYQs") },
                                        label = { Text("PYQs") },
                                        selected = currentRoute == "pyqs",
                                        onClick = { navController.navigate("pyqs") }
                                    )
                                    NavigationBarItem(
                                        icon = { Icon(Icons.Default.PictureAsPdf, contentDescription = "Notes") },
                                        label = { Text("Notes") },
                                        selected = currentRoute == "notes",
                                        onClick = { navController.navigate("notes") }
                                    )
                                    NavigationBarItem(
                                        icon = { Icon(Icons.Default.Quiz, contentDescription = "Quizzes") },
                                        label = { Text("Quizzes") },
                                        selected = currentRoute == "quizzes",
                                        onClick = { navController.navigate("quizzes") }
                                    )
                                }
                            }
                        }
                    ) { innerPadding ->
                        NavHost(
                            navController = navController,
                            startDestination = "home",
                            modifier = Modifier.padding(innerPadding)
                        ) {
                            composable("home") {
                                HomeScreen(
                                    userProfile = currentUser!!,
                                    onNavigate = { route -> navController.navigate(route) },
                                    onSelectLecture = { lecture -> selectedLectureForModal = lecture }
                                )
                            }
                            composable("lectures") {
                                LecturesScreen(
                                    onBack = { navController.popBackStack() },
                                    onSelectLecture = { lecture -> selectedLectureForModal = lecture }
                                )
                            }
                            composable("pyqs") {
                                PyqScreen(onBack = { navController.popBackStack() })
                            }
                            composable("notes") {
                                NotesScreen(onBack = { navController.popBackStack() })
                            }
                            composable("quizzes") {
                                QuizScreen(onBack = { navController.popBackStack() })
                            }

                            composable("profile") {
                                ProfileScreen(
                                    userProfile = currentUser!!,
                                    onLogout = { currentUser = null },
                                    onBack = { navController.popBackStack() }
                                )
                            }
                        }

                        // Lecture Player Modal
                        selectedLectureForModal?.let { lecture ->
                            AlertDialog(
                                onDismissRequest = { selectedLectureForModal = null },
                                title = { Text(lecture.title) },
                                text = {
                                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                        Badge(containerColor = MaterialTheme.colorScheme.primaryContainer) {
                                            Text(lecture.subject)
                                        }
                                        Text(text = "Faculty: ${lecture.instructor}")
                                        Text(text = "Duration: ${lecture.duration}")
                                        Spacer(modifier = Modifier.height(8.dp))
                                        Text(text = lecture.description)
                                        Spacer(modifier = Modifier.height(12.dp))
                                        Surface(
                                            modifier = Modifier.fillMaxWidth().height(140.dp),
                                            shape = RoundedCornerShape(12.dp),
                                            color = MaterialTheme.colorScheme.surfaceVariant
                                        ) {
                                            Box(contentAlignment = Alignment.Center) {
                                                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                                    Icon(Icons.Default.PlayCircle, contentDescription = null, modifier = Modifier.size(48.dp), tint = MaterialTheme.colorScheme.primary)
                                                    Spacer(modifier = Modifier.height(4.dp))
                                                    Text("Streaming Lecture Video", fontSize = 13.sp, fontWeight = FontWeight.SemiBold)
                                                }
                                            }
                                        }
                                    }
                                },
                                confirmButton = {
                                    Button(onClick = { selectedLectureForModal = null }) {
                                        Text("Close Player")
                                    }
                                }
                            )
                        }
                    }
                }
            }
        }
    }
}
