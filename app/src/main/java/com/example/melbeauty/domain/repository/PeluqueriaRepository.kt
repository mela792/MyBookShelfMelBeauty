package com.example.melbeauty.domain.repository

import com.example.melbeauty.domain.model.Peluqueria

interface PeluqueriaRepository {

    fun obtenerPeluquerias(): List<Peluqueria>

}
