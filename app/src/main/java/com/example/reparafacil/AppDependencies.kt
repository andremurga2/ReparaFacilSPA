package com.example.reparafacil
import android.content.Context
import androidx.room.Room
import com.example.reparafacil.data.local.database.AppDatabase
import com.example.reparafacil.data.local.SessionManager
import com.example.reparafacil.data.remote.RetrofitClient
import com.example.reparafacil.repository.ReparacionRepository

object AppDependencies {
    private var appDatabase: AppDatabase? = null
    private var sessionManager: SessionManager? = null

    fun init(context: Context) {
        appDatabase = Room.databaseBuilder(context, AppDatabase::class.java, "reparafacil_db").build()
        sessionManager = SessionManager(context)
    }

    fun provideSessionManager(): SessionManager = sessionManager!!
    fun provideRepository(): ReparacionRepository {
        val dao = appDatabase!!.reparacionDao()
        val api = RetrofitClient.apiService
        return ReparacionRepository(dao, api)
    }
}
