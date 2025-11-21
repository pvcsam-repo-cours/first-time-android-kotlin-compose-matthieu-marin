package fr.upjv.app_cours_ccm2.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import fr.upjv.app_cours_ccm2.data.local.model.AndroidVersionEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface AndroidVersionDao {


    @Query("SELECT * FROM android_version ORDER BY versionName ASC")
    fun selectAll(): Flow<List<AndroidVersionEntity>>


    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(androidVersion: AndroidVersionEntity)

    @Query("DELETE FROM android_version")
    suspend fun deleteAll()
}
