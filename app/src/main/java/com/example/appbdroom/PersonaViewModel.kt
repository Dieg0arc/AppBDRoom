package com.example.appbdroom

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.appbdroom.data.PersonaEntity
import kotlinx.coroutines.launch

class PersonaViewModel(application: Application) : AndroidViewModel(application) {

    private val dao = DatabaseProvider
        .getDatabase(application)
        .personaDao()

    val listaPersonas = dao.obtenerTodas()

    fun insertar(persona: PersonaEntity) {
        viewModelScope.launch {
            dao.insertar(persona)
        }
    }
}
