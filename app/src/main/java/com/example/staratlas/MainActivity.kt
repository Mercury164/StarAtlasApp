package com.example.staratlas

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { App() }
    }
}

@Composable
fun App() {
    MaterialTheme {
        Surface(Modifier.fillMaxSize()) {
            StarAtlasQuiz()
        }
    }
}

private data class Question(
    val imageRes: Int,
    val correctName: String,
    val options: List<String>
)

@Composable
private fun StarAtlasQuiz() {
    val allObjects = remember { SpaceObjects.all() }
    var started by remember { mutableStateOf(false) }

    var questionIndex by remember { mutableIntStateOf(0) }
    var score by remember { mutableIntStateOf(0) }
    var questions by remember { mutableStateOf(emptyList<Question>()) }

    fun startGame() {
        val picked = allObjects.shuffled().take(10)
        val allNames = allObjects.map { it.name }

        questions = picked.map { obj ->
            val wrong = (allNames - obj.name).shuffled().take(3)
            val options = (wrong + obj.name).shuffled()
            Question(
                imageRes = obj.imageRes,
                correctName = obj.name,
                options = options
            )
        }
        questionIndex = 0
        score = 0
        started = true
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF0B1020))
            .padding(16.dp)
    ) {
        when {
            !started -> StartScreen(onStart = { startGame() })

            questionIndex >= questions.size -> ResultScreen(
                score = score,
                total = questions.size,
                onRestart = { startGame() }
            )

            else -> {
                val q = questions[questionIndex]
                QuestionScreen(
                    index = questionIndex,
                    total = questions.size,
                    question = q,
                    score = score,
                    onAnswer = { chosen ->
                        if (chosen == q.correctName) score += 1
                        questionIndex += 1
                    }
                )
            }
        }
    }
}

@Composable
private fun StartScreen(onStart: () -> Unit) {
    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Звёздный атлас",
            color = Color.White,
            style = MaterialTheme.typography.headlineLarge,
            fontWeight = FontWeight.SemiBold,
            textAlign = TextAlign.Center
        )
        Spacer(Modifier.height(8.dp))
        Text(
            text = "Викторина: 10 вопросов, 4 варианта ответа.\nУгадай космический объект по картинке!",
            color = Color(0xFFB9C4FF),
            style = MaterialTheme.typography.bodyLarge,
            textAlign = TextAlign.Center
        )
        Spacer(Modifier.height(20.dp))
        Button(
            onClick = onStart,
            shape = RoundedCornerShape(14.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF4D7CFF))
        ) {
            Text("Начать", color = Color.White)
        }

    }
}

@Composable
private fun QuestionScreen(
    index: Int,
    total: Int,
    question: Question,
    score: Int,
    onAnswer: (String) -> Unit
) {
    Column(Modifier.fillMaxSize()) {

        Row(
            Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Вопрос ${index + 1} из $total",
                color = Color.White,
                style = MaterialTheme.typography.titleMedium
            )
            Text(
                text = "Счёт: $score",
                color = Color(0xFFB9C4FF),
                style = MaterialTheme.typography.titleSmall
            )
        }

        Spacer(Modifier.height(12.dp))

        Card(
            modifier = Modifier
                .fillMaxWidth()
                .height(260.dp),
            shape = RoundedCornerShape(18.dp),
            colors = CardDefaults.cardColors(containerColor = Color(0xFF141B33)),
            elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
        ) {
            Image(
                painter = painterResource(id = question.imageRes),
                contentDescription = "Космический объект",
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.Crop
            )
        }

        Spacer(Modifier.height(14.dp))

        Text(
            text = "Кто на картинке?",
            color = Color.White,
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.SemiBold
        )

        Spacer(Modifier.height(10.dp))

        question.options.forEach { option ->
            Button(
                onClick = { onAnswer(option) },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 6.dp),
                shape = RoundedCornerShape(14.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF23305A))
            ) {
                Text(option, color = Color.White, textAlign = TextAlign.Center)
            }
        }

        Spacer(Modifier.height(10.dp))


    }
}

@Composable
private fun ResultScreen(score: Int, total: Int, onRestart: () -> Unit) {
    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Готово!",
            color = Color.White,
            style = MaterialTheme.typography.headlineLarge,
            fontWeight = FontWeight.SemiBold
        )
        Spacer(Modifier.height(10.dp))
        Text(
            text = "Результат: $score из $total",
            color = Color(0xFFB9C4FF),
            style = MaterialTheme.typography.titleLarge
        )
        Spacer(Modifier.height(18.dp))
        Button(
            onClick = onRestart,
            shape = RoundedCornerShape(14.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF4D7CFF))
        ) {
            Text("Играть ещё раз", color = Color.White)
        }
    }
}
