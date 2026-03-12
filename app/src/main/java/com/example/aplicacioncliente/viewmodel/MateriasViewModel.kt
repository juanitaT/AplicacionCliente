package com.example.aplicacioncliente.viewmodel

import android.app.Application
import android.net.Uri
import androidx.lifecycle.AndroidViewModel
import androidx.compose.runtime.mutableStateListOf
import com.example.aplicacioncliente.data.Materia

//import com.example.consultaacademicacliente.data.Materia

class MateriasViewModel(application: Application) : AndroidViewModel(application) {

    private val URI_PROVIDER = Uri.parse(
        "content://com.example.sicenet.provider/carga_academica"
    )

    var materias = mutableStateListOf<Materia>()
        private set

    fun cargarMaterias() {

        val resolver = getApplication<Application>().contentResolver

        val cursor = resolver.query(
            URI_PROVIDER,
            null,
            null,
            null,
            null
        )

        cursor?.let {

            materias.clear()

            while (it.moveToNext()) {

                val clave = it.getString(it.getColumnIndexOrThrow("claveMateria"))
                val nombre = it.getString(it.getColumnIndexOrThrow("nombreMateria"))
                val grupo = it.getString(it.getColumnIndexOrThrow("grupo"))
                val docente = it.getString(it.getColumnIndexOrThrow("docente"))
                val creditos = it.getInt(it.getColumnIndexOrThrow("creditos"))
                val horario = it.getString(it.getColumnIndexOrThrow("horario"))
                val semestre = it.getInt(it.getColumnIndexOrThrow("semestre"))

                materias.add(
                    Materia(
                        claveMateria = clave,
                        nombreMateria = nombre,
                        grupo = grupo,
                        docente = docente,
                        creditos = creditos,
                        horario = horario,
                        semestre = semestre
                    )
                )
            }

            it.close()
        }
    }
}