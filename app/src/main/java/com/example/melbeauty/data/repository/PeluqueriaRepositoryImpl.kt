package com.example.melbeauty.data.repository

import com.example.melbeauty.domain.model.Peluqueria
import com.example.melbeauty.domain.repository.PeluqueriaRepository

class PeluqueriaRepositoryImpl : PeluqueriaRepository {

    override fun obtenerPeluquerias(): List<Peluqueria> {

        return listOf(
            Peluqueria(1, "Pascual Peluquerías - Nuevo Centro",
                "Av. Pío XII, s/n, Nuevo Centro, Valencia",
                "963495295", "Peluquería en centro comercial"),

            Peluqueria(2, "TONI&GUY - Aqua",
                "Luis Bolinches Company, s/n, Valencia",
                "960913340", "Peluquería en centro comercial"),

            Peluqueria(3, "TOOL Valencia - Arena",
                "C. Santa Genoveva Torres, 21, Valencia",
                "963456506", "Peluquería en centro comercial"),

            Peluqueria(4, "Mia Center - Nuevo Centro",
                "Av. Pío XII, 2, local 18, Valencia",
                "963475952", "Peluquería y estética"),

            Peluqueria(5, "Alex Jordán Peluquería",
                "C. Colón, 27, Valencia",
                "963106197", "Peluquería en El Corte Inglés"),

            Peluqueria(6, "TONI&GUY - Valencia Centro",
                "C. Félix Pizcueta, 9, Valencia",
                "963529020", "Corte, color y peinado"),

            Peluqueria(7, "DeSancho Estilistas",
                "Av. Reino de Valencia, 7, Valencia",
                "963956700", "Peluquería y tratamientos capilares"),

            Peluqueria(8, "Jaime Lozano Peluqueros",
                "Gran Vía Germanías, 12, Valencia",
                "693944979", "Peluquería y estilismo"),

            Peluqueria(9, "ROHO Hair & Beauty",
                "C. Castellón, 22, Valencia",
                "689843642", "Peluquería y belleza"),

            Peluqueria(10, "Juanvi Camarasa Hair Studio",
                "C. Salamanca, 2, Valencia",
                "961113879", "Peluquería y estilismo"),

            Peluqueria(11, "Simbiosis Peluquería",
                "C. Joaquín Costa, 20, Valencia",
                "960067424", "Peluquería"),

            Peluqueria(12, "Cabells",
                "Gran Vía Marqués del Turia, 7, Valencia",
                "963944886", "Peluquería unisex"),

            Peluqueria(13, "StudioC Valencia",
                "C. Jorge Juan, 31, Valencia",
                "963534587", "Peluquería y coloración"),

            Peluqueria(14, "Peluquería Pelojet",
                "C. Dénia, 59, Valencia",
                "610457102", "Peluquería"),

            Peluqueria(15, "Marco Aldany",
                "C. Sangre, 5, Valencia",
                "963292478", "Peluquería y belleza"),

            Peluqueria(16, "Bellas Spa",
                "C. Emperador, 7, Valencia",
                "651679905", "Peluquería y estética")
        )
    }
}

