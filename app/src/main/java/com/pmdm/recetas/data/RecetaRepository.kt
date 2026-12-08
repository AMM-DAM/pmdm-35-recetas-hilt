package com.pmdm.recetas.data

import com.pmdm.recetas.data.mocks.RecetaDaoMock
import com.pmdm.recetas.data.mocks.RecetaMock
import com.pmdm.recetas.models.Receta
import javax.inject.Inject

class RecetaRepository @Inject constructor(
    private val dao: RecetaDaoMock
){

    fun get(): List<Receta> = dao.get().map(RecetaMock::toReceta)
    fun updateReceta(recetaRemota: Receta) =
        dao.updateReceta(recetaRemota.toRecetaMock())
}