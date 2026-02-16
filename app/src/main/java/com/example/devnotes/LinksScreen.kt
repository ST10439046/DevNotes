package com.example.devnotes

import android.os.Build
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp


val categories = listOf(
    "Documentation",
    "Tutorials",
    "Tools",
    "GitHub Repositories",
    "Q&A"
)

@Composable
fun LinksScreen() {

    var title by remember { mutableStateOf("") }
    var url by remember { mutableStateOf("") }
    var selectedCategory by remember { mutableStateOf(categories[0]) }

    val links = remember { mutableStateListOf<DevLinks>() }
    var idCounter by remember { mutableStateOf(0) }

    Column(Modifier.padding(16.dp)) {

        OutlinedTextField(
            value = title,
            onValueChange = { title = it },
            label = { Text("Title") }
        )

        OutlinedTextField(
            value = url,
            onValueChange = { url = it },
            label = { Text("URL") }
        )

        DropdownMenuBox(
            selectedCategory = selectedCategory,
            categories = categories,
            onCategorySelected = {
                val it = ""
                selectedCategory = it
            }
        )

        Button(
            onClick = {
                if (title.isNotBlank() && url.isNotBlank()) {
                    links.add(
                        DevLinks(
                            idCounter++,
                            title,
                            url,
                            selectedCategory
                        )
                    )
                    title = ""
                    url = ""
                }
            }
        ) {
            Text("Save Link")
        }

        LazyColumn {
            items(links, key = { it.id }) { link ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 6.dp)
                ) {
                    Column(Modifier.padding(12.dp)) {
                        Text(link.title)
                        Text(link.url)
                        Text("Category: ${link.category}")

                        Row {
                            Text(
                                "Delete",
                                modifier = Modifier.clickable {
                                    links.remove(link)
                                }
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun DropdownMenuBox(
    selectedCategory: String,
    categories: List<String>,
    onCategorySelected: () -> Unit
) {
    TODO("Not yet implemented")
}


