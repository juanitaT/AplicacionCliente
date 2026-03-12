package com.example.aplicacioncliente

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.aplicacioncliente.viewmodel.CardexViewModel
import com.example.aplicacioncliente.viewmodel.MateriasViewModel

class MainActivity : ComponentActivity() {
    private val materiasViewModel: MateriasViewModel by viewModels()
    private val cardexViewModel: CardexViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {

            PantallaPrincipal(
                materiasViewModel,
                cardexViewModel
            )
        }
    }
}

@Composable
fun PantallaPrincipal(
    materiasViewModel: MateriasViewModel,
    cardexViewModel: CardexViewModel
) {

    var pantalla by remember { mutableStateOf("carga") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        Button(
            onClick = { pantalla = "carga" },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Ver Carga Académica")
        }

        Spacer(modifier = Modifier.height(10.dp))

        Button(
            onClick = { pantalla = "cardex" },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Ver Kardex")
        }

        Spacer(modifier = Modifier.height(20.dp))

        when (pantalla) {

            "carga" -> {
                PantallaMaterias(materiasViewModel)
            }

            "cardex" -> {
                PantallaCardex(cardexViewModel)
            }
        }
    }
}

@Composable
fun PantallaMaterias(viewModel: MateriasViewModel) {

    val materias = viewModel.materias

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        Button(
            onClick = { viewModel.cargarMaterias() },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Cargar Carga Académica")
        }

        Spacer(modifier = Modifier.height(20.dp))

        LazyColumn {

            items(materias) { materia ->

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 12.dp)
                ) {

                    Column(
                        modifier = Modifier.padding(16.dp)
                    ) {

                        Text(
                            text = materia.nombreMateria,
                            style = MaterialTheme.typography.titleMedium
                        )

                        Spacer(modifier = Modifier.height(6.dp))

                        Text("Clave: ${materia.claveMateria}")
                        Text("Grupo: ${materia.grupo}")
                        Text("Docente: ${materia.docente}")
                        Text("Créditos: ${materia.creditos}")
                        Text("Horario: ${materia.horario}")
                        Text("Semestre: ${materia.semestre}")
                    }
                }
            }
        }
    }
}

@Composable
fun PantallaCardex(viewModel: CardexViewModel) {

    val kardex = viewModel.kardex

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        Button(
            onClick = { viewModel.cargarCardex() },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Cargar Kardex")
        }

        Spacer(modifier = Modifier.height(20.dp))

        LazyColumn {

            items(kardex) { materia ->

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 12.dp)
                ) {

                    Column(
                        modifier = Modifier.padding(16.dp)
                    ) {

                        Text(
                            text = materia.materia,
                            style = MaterialTheme.typography.titleMedium
                        )

                        Spacer(modifier = Modifier.height(6.dp))

                        Text("Calificación: ${materia.calificacion}")
                        Text("Acreditado: ${materia.acreditado}")
                        Text("Periodo: ${materia.periodo}")
                    }
                }
            }
        }
    }
}