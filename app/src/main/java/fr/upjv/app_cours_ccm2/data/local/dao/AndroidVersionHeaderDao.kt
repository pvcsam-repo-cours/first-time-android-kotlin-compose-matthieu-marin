package fr.upjv.app_cours_ccm2.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import fr.upjv.app_cours_ccm2.data.local.model.AndroidVersionHeaderEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface AndroidVersionHeaderDao {

    @Query("SELECT * FROM android_version_header ORDER BY versionName ASC")
    fun selectAll(): Flow<List<AndroidVersionHeaderEntity>>

    @Query("SELECT * FROM android_version_header WHERE versionName = :versionName LIMIT 1")
    suspend fun getByVersionName(versionName: String): AndroidVersionHeaderEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    fun insert(header: AndroidVersionHeaderEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    fun insertAll(headers: List<AndroidVersionHeaderEntity>)

    @Query("DELETE FROM android_version_header")
    fun deleteAll()
}

