package com.example.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Assignment
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.HelpOutline
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.PyqPaper
import com.example.data.Repository

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PyqScreen(
    onBack: () -> Unit
) {
    var selectedPaper by remember { mutableStateOf<PyqPaper?>(null) }
    val userAnswers = remember { mutableStateMapOf<Int, Int>() }
    var showResults by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(selectedPaper?.title ?: "Exam PYQs & Question Bank") },
                navigationIcon = {
                    IconButton(onClick = {
                        if (selectedPaper != null) {
                            selectedPaper = null
                            userAnswers.clear()
                            showResults = false
                        } else {
                            onBack()
                        }
                    }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { padding ->
        if (selectedPaper == null) {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding)
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                item {
                    Text(
                        text = "Previous Year Question Papers (PYQ)",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = "Practice university and board exam papers with verified answers and explanations.",
                        fontSize = 12.sp,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }

                items(Repository.samplePyqs) { paper ->
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { selectedPaper = paper },
                        shape = RoundedCornerShape(16.dp),
                        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                    ) {
                        Row(
                            modifier = Modifier.padding(16.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                imageVector = Icons.Default.Assignment,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.size(40.dp)
                            )
                            Spacer(modifier = Modifier.width(16.dp))
                            Column(modifier = Modifier.weight(1f)) {
                                Badge(containerColor = MaterialTheme.colorScheme.secondaryContainer) {
                                    Text("Year: ${paper.year} • ${paper.subject}")
                                }
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(
                                    text = paper.title,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 15.sp
                                )
                                Text(
                                    text = "${paper.totalQuestions} Questions included",
                                    fontSize = 12.sp,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                    }
                }
            }
        } else {
            val paper = selectedPaper!!
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding)
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                item {
                    Text(
                        text = paper.title,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = "Select your answers and check instant explanations.",
                        fontSize = 12.sp,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }

                items(paper.questions.indices.toList()) { index ->
                    val q = paper.questions[index]
                    val chosenOpt = userAnswers[index]

                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(14.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = MaterialTheme.colorScheme.surfaceVariant
                        )
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text(
                                text = "Q${index + 1}: ${q.question}",
                                fontWeight = FontWeight.Bold,
                                fontSize = 14.sp
                            )
                            Spacer(modifier = Modifier.height(8.dp))

                            q.options.forEachIndexed { optIdx, optText ->
                                val isSelected = chosenOpt == optIdx
                                val isCorrect = q.correctAnswerIndex == optIdx

                                val btnColor = if (showResults) {
                                    if (isCorrect) MaterialTheme.colorScheme.primaryContainer
                                    else if (isSelected) MaterialTheme.colorScheme.errorContainer
                                    else MaterialTheme.colorScheme.surface
                                } else {
                                    if (isSelected) MaterialTheme.colorScheme.primaryContainer
                                    else MaterialTheme.colorScheme.surface
                                }

                                Surface(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(vertical = 4.dp)
                                        .clickable {
                                            if (!showResults) userAnswers[index] = optIdx
                                        },
                                    shape = RoundedCornerShape(8.dp),
                                    color = btnColor
                                ) {
                                    Row(
                                        modifier = Modifier.padding(10.dp),
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        RadioButton(
                                            selected = isSelected,
                                            onClick = { if (!showResults) userAnswers[index] = optIdx }
                                        )
                                        Spacer(modifier = Modifier.width(8.dp))
                                        Text(text = optText, fontSize = 13.sp)
                                    }
                                }
                            }

                            if (showResults) {
                                Spacer(modifier = Modifier.height(8.dp))
                                Text(
                                    text = "Explanation: ${q.explanation}",
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.Medium,
                                    color = MaterialTheme.colorScheme.primary
                                )
                            }
                        }
                    }
                }

                item {
                    Button(
                        onClick = { showResults = true },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(50.dp),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Text(if (showResults) "Reviewing Answers" else "Submit & View Answers")
                    }
                    Spacer(modifier = Modifier.height(24.dp))
                }
            }
        }
    }
}
