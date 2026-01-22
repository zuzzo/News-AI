package com.prova.news.ui.screens.scan

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.prova.news.data.repository.RepositoryProvider

@Composable
fun ScanScreen() {
    val context = LocalContext.current
    val viewModel: ScanViewModel = viewModel(factory = ScanViewModel.Factory(RepositoryProvider(context)))
    val state by viewModel.uiState.collectAsState()

    var apiKey by remember { mutableStateOf("") }
    var country by remember { mutableStateOf("") }
    var language by remember { mutableStateOf("") }
    var category by remember { mutableStateOf("") }

    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(text = "Scansione testate (NewsAPI)")

        OutlinedTextField(
            value = apiKey,
            onValueChange = { apiKey = it },
            label = { Text("API Key") },
            modifier = Modifier.fillMaxWidth()
        )

        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            OutlinedTextField(
                value = country,
                onValueChange = { country = it },
                label = { Text("Paese (es. it)") },
                modifier = Modifier.weight(1f)
            )
            OutlinedTextField(
                value = language,
                onValueChange = { language = it },
                label = { Text("Lingua (es. it)") },
                modifier = Modifier.weight(1f)
            )
        }

        OutlinedTextField(
            value = category,
            onValueChange = { category = it },
            label = { Text("Categoria (opzionale)") },
            modifier = Modifier.fillMaxWidth()
        )

        Button(
            onClick = {
                viewModel.scan(
                    apiKey = apiKey,
                    country = country.ifBlank { null },
                    language = language.ifBlank { null },
                    category = category.ifBlank { null }
                )
            },
            enabled = apiKey.isNotBlank()
        ) {
            Text(text = "Cerca testate")
        }

        Button(
            onClick = { viewModel.ingestEnabled() },
            enabled = !state.isLoading
        ) {
            Text(text = "Importa articoli RSS")
        }

        if (state.isLoading) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                CircularProgressIndicator(modifier = Modifier.size(20.dp))
                Spacer(modifier = Modifier.width(8.dp))
                Text(text = "Caricamento...")
            }
        }

        state.error?.let { Text(text = it) }
        state.ingestCount?.let { Text(text = "Articoli importati: $it") }

        LazyColumn(contentPadding = PaddingValues(bottom = 24.dp)) {
            items(state.results) { item ->
                Row(
                    modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Checkbox(
                        checked = item.isEnabled,
                        onCheckedChange = { checked -> viewModel.toggleEnabled(item.id, checked) }
                    )
                    Column(modifier = Modifier.weight(1f)) {
                        Text(text = item.name)
                        Text(text = item.siteUrl)
                        Text(text = item.rssUrl ?: "RSS non trovato")
                    }
                }
            }
        }
    }
}
