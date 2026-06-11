package com.example.appbdroom

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.appbdroom.data.PersonaEntity

@Composable
fun PantallaPersona(viewModel: PersonaViewModel) {

    var telefono by remember { mutableStateOf("") }
    var nombre by remember { mutableStateOf("") }
    var edad by remember { mutableStateOf("") }
    var genero by remember { mutableStateOf("") }

    val lista by viewModel.listaPersonas.collectAsState(initial = emptyList())

    Column(modifier = Modifier.padding(16.dp)) {

        Text("Registro de Persona")

        OutlinedTextField(telefono, { telefono = it }, label = { Text("Teléfono") })
        OutlinedTextField(nombre, { nombre = it }, label = { Text("Nombre") })
        OutlinedTextField(edad, { edad = it }, label = { Text("Edad") })
        OutlinedTextField(genero, { genero = it }, label = { Text("Género") })

        Button(onClick = {
            val persona = PersonaEntity(
                telefono,
                nombre,
                edad.toIntOrNull() ?: 0,
                genero
            )
            viewModel.insertar(persona)
        }) {
            Text("Guardar")
        }

        Spacer(modifier = Modifier.height(16.dp))

        Text("Lista de personas")

        LazyColumn {
            items(lista) { persona ->
                Text("${persona.nombre} - ${persona.telefono}")
            }
        }
    }
}
