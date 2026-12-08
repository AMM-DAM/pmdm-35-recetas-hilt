package com.pmdm.recetas.data.mocks

import javax.inject.Inject

class RecetaDaoMock @Inject constructor(){
    private var recetas = mutableListOf(
        RecetaMock(
            name = "Magdalenas de la abuela",
            description = "Fabulosas magdalenas con pepitas de chocolate y un suave sabor a naranja.",
            chef = "Carlos Arguiñano",
            urlPhoto = "http://10.0.2.2/recetas/magdalenas.png",
            likes = 8,
            liked = false
        ),
        RecetaMock(
            name = "Pan casero con tomates secos",
            description = "Novedoso pan casero con un estimulante sabor a tomates secos, perfecto para acompañar platos de cuchara",
            chef = "Carlos Arguiñano",
            urlPhoto = "http://10.0.2.2/recetas/pan.png",
            likes = 3,
            liked = false
        ),
        RecetaMock(
            name = "Ensalada multicolor con nueces",
            description = "Receta sencilla y rápida que dejará impresionados a todos tus invitados.",
            chef = "Sonia de la Oz",
            urlPhoto = "http://10.0.2.2/recetas/ensalada.png",
            likes = 5,
            liked = false
        ),
        RecetaMock(
            name = "Caldo de almendras, pasas y calabaza",
            description = "Estupenda sopa vejetal de invierno, con un sabor exótico inmejorable",
            chef = "Mohamed Aldalay",
            urlPhoto = null,
            likes = 12,
            liked = false
        )
    )

    fun get(): List<RecetaMock> = recetas
    fun updateReceta(recetaRemota: RecetaMock) {
        if (recetas.firstOrNull { it.name == recetaRemota.name } != null) {
            recetas.removeIf { it.name == recetaRemota.name }
        }
        recetas.add(recetaRemota)
    }
}
