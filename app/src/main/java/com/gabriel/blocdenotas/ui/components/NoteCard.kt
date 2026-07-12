package com.gabriel.blocdenotas.ui.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.gabriel.blocdenotas.domain.Note


@Composable
fun NoteCard(
    note: Note
){
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp)
    ){
        Column(
            modifier = Modifier.padding(16.dp)
        ){
            Text(text = note.title)
            Text(text = note.content)
        }
    }
}