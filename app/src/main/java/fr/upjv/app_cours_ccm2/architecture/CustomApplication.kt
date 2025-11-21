package fr.upjv.app_cours_ccm2.architecture

import android.app.Application
import androidx.room.Room
import fr.upjv.app_cours_ccm2.data.local.RoomDatabase

class CustomApplication : Application() {


    companion object {
        lateinit var instance: CustomApplication
    }


    val applicationDatabase: RoomDatabase by lazy {
        Room.databaseBuilder(
            applicationContext,
            RoomDatabase::class.java,
            "MyDatabaseName"
        ).fallbackToDestructiveMigration(false)
            .build()
    }


    override fun onCreate() {
        super.onCreate()
        instance = this
    }
}
