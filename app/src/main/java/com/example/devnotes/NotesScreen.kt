package com.example.devnotes

import android.os.Build
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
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

@Composable
fun NotesScreen() {

    var noteText by remember { mutableStateOf("") }
    val notes = remember { mutableStateListOf<DevNotes>() }
    var idCounter by remember { mutableStateOf(0) }

    Column(Modifier.padding(16.dp)) {

        OutlinedTextField(
            value = noteText,
            onValueChange = { noteText = it },
            label = { Text("Enter Note") },
            modifier = Modifier.fillMaxWidth()
        )

        Button(
            onClick = {
                if (noteText.isNotBlank()) {
                    notes.add(DevNotes(idCounter++, noteText))
                    noteText = ""
                }
            },
            modifier = Modifier.padding(top = 8.dp)
        ) {
            Text("Add Note")
        }

        Spacer(modifier = Modifier.height(16.dp))

        LazyColumn {
            items(notes, key = { it.id }) { note ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 4.dp)
                ) {
                    Row(
                        modifier = Modifier.padding(12.dp),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(note.content)
                        Text(
                            "Delete",
                            modifier = Modifier.clickable {
                                notes.remove(note)
                            }
                        )
                    }
                }
            }
        }
    }
}
