package com.example.melbeauty.data.repository

import com.example.melbeauty.domain.model.Peluqueria
import com.example.melbeauty.domain.repository.PeluqueriaRepository

class PeluqueriaRepositoryImpl : PeluqueriaRepository {

    override fun obtenerPeluquerias(): List<Peluqueria> {

        return listOf(
            Peluqueria(
                id = 1,
                nombre = "Beauty Studio",
                direccion = "Calle Mayor 10",
                telefono = "600123456",
                descripcion = "Peluquería y tratamientos de belleza"
            ),
            Peluqueria(
                id = 2,
                nombre = "Salon Glam",
                direccion = "Avenida Central 25",
                telefono = "600654321",
                descripcion = "Especialistas en peluquería y estética"
            )
        )
    }
}
