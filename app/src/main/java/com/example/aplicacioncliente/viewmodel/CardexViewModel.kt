package com.example.aplicacioncliente.viewmodel

import android.app.Application
import android.net.Uri
import androidx.lifecycle.AndroidViewModel
import androidx.compose.runtime.mutableStateListOf
import com.example.aplicacioncliente.data.cardex

//import com.example.consultaacademicacliente.data.Cardex


class CardexViewModel(application: Application) : AndroidViewModel(application) {

    private val URI_PROVIDER = Uri.parse(
        "content://com.example.sicenet.provider/cardex"
    )

    var kardex = mutableStateListOf<cardex>()
        private set

    fun cargarCardex() {

        val resolver = getApplication<Application>().contentResolver

        val cursor = resolver.query(
            URI_PROVIDER,
            null,
            null,
            null,
            null
        )

        cursor?.let {

            kardex.clear()

            while (it.moveToNext()) {

                val materia = it.getString(it.getColumnIndexOrThrow("materia"))
                val calificacion = it.getInt(it.getColumnIndexOrThrow("calificacion"))
                val acreditado = it.getString(it.getColumnIndexOrThrow("acreditado"))
                val periodo = it.getString(it.getColumnIndexOrThrow("periodo"))

                kardex.add(
                    cardex(
                        materia = materia,
                        calificacion = calificacion,
                        acreditado = acreditado,
                        periodo = periodo
                    )
                )
            }

            it.close()
        }
    }
}