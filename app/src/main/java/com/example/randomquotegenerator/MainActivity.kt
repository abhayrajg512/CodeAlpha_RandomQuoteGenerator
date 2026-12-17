package com.example.randomquotegenerator

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp

private data class Quote(
    val text: String,
    val author: String
)

private val quotes = listOf(
    Quote("Well done is better than well said.", "Benjamin Franklin"),
    Quote("Brevity is the soul of wit.", "William Shakespeare"),
    Quote("I think, therefore I am.", "René Descartes"),
    Quote("Knowledge itself is power.", "Francis Bacon"),
    Quote("Hope is the thing with feathers.", "Emily Dickinson")
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            MaterialTheme {
                RandomQuoteScreen()
            }
        }
    }
}

@Composable
private fun RandomQuoteScreen() {
    var quoteIndex by rememberSaveable {
        mutableIntStateOf(quotes.indices.random())
    }

    val currentQuote = quotes[quoteIndex]

    Surface(modifier = Modifier.fillMaxSize()) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .safeDrawingPadding()
                .verticalScroll(rememberScrollState())
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = "Random Quote Generator",
                style = MaterialTheme.typography.headlineMedium,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(24.dp))

            Card(modifier = Modifier.fillMaxWidth()) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(24.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    Text(
                        text = "“${currentQuote.text}”",
                        style = MaterialTheme.typography.headlineSmall
                    )

                    Text(
                        text = currentQuote.author,
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.primary
                    )
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            Button(
                onClick = {
                    val otherIndices = quotes.indices.filter { it != quoteIndex }
                    quoteIndex = otherIndices.random()
                }
            ) {
                Text("New Quote")
            }
        }
    }
}