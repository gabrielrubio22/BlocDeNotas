package com.gabriel.blocdenotas.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.gabriel.blocdenotas.domain.Note
import com.gabriel.blocdenotas.ui.components.NoteCard

private val mockNotes = listOf(

    Note(
        id = 1,
        title = "Comprar mercado",
        content = "Leche\nHuevos\nPan",
        createdAt = System.currentTimeMillis(),
        updatedAt = System.currentTimeMillis()
    ),
    Note(
        id = 2,
        title = "Ideas",
        content = "Crear una app Andorid",
        createdAt = System.currentTimeMillis(),
        updatedAt = System.currentTimeMillis()
    ),
    Note(
        id = 3,
        title = "Recordatorio",
        content = "Estudiar Jetpack compose",
        createdAt = System.currentTimeMillis(),
        updatedAt = System.currentTimeMillis()
    )

)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    onAddNoteClick: () -> Unit
) {

    var contador by remember {
        mutableStateOf(0)
    }

    var notes by remember {
        mutableStateOf(mockNotes)
    }

    Scaffold(

        topBar = {

            TopAppBar(

                title = {
                    Text("Bloc de Notas")
                }

            )

        },

        floatingActionButton = {

            FloatingActionButton(
                onClick = onAddNoteClick
            ) {

                Icon(
                    imageVector = Icons.Default.Add,
                    contentDescription = "Agregar nota"
                )

            }

        }

    ) { innerPadding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp)
        ) {
            Text(
                text = "Contador: $contador"
            )
            Spacer(
                modifier = Modifier.height(16.dp)
            )
            LazyColumn(

                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
                    .padding(16.dp),

                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally

            ) {

                items(notes) { note ->
                    NoteCard(note = note)
                }

            }
        }


    }

}



