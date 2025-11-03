package com.example.reparafacil.repository
import com.example.reparafacil.data.local.dao.ReparacionDao
import com.example.reparafacil.data.local.entity.Reparacion
import com.example.reparafacil.data.remote.ApiService
import kotlinx.coroutines.flow.Flow

class ReparacionRepository(
    private val dao: ReparacionDao,
    private val api: ApiService
) {
    // Local CRUD
    fun getLocalReparaciones(): Flow<List<Reparacion>> = dao.getAll()

    suspend fun addLocal(reparacion: Reparacion) {
        dao.insert(reparacion)
    }

    suspend fun updateLocal(reparacion: Reparacion) {
        dao.update(reparacion)
    }

    suspend fun deleteLocal(reparacion: Reparacion) {
        dao.delete(reparacion)
    }

    // Remote (ejemplo sencillo)
    suspend fun fetchRemoteReparaciones() = api.listReparaciones()

    suspend fun createRemote(reparacionDto: com.example.reparafacil.data.remote.ReparacionDto) =
        api.createReparacion(reparacionDto)
}
