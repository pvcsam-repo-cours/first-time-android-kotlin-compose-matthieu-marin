package fr.upjv.app_cours_ccm2.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import fr.upjv.app_cours_ccm2.data.local.dao.AndroidVersionDao
import fr.upjv.app_cours_ccm2.data.local.dao.AndroidVersionHeaderDao
import fr.upjv.app_cours_ccm2.data.local.model.AndroidVersionEntity
import fr.upjv.app_cours_ccm2.data.local.model.AndroidVersionHeaderEntity

@Database(
    entities = [
        AndroidVersionEntity::class,
        AndroidVersionHeaderEntity::class
    ],
    version = 2,
    exportSchema = false
)
abstract class RoomDatabase : RoomDatabase() {

    abstract fun androidVersionDao(): AndroidVersionDao

    abstract fun androidVersionHeaderDao(): AndroidVersionHeaderDao
}