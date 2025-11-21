package fr.upjv.app_cours_ccm2.data.local.model

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "android_version")
data class AndroidVersionEntity(
    @PrimaryKey(autoGenerate = true)
    var id: Long = 0,


    @ColumnInfo(name = "versionName")
    val versionName: String,


    @ColumnInfo(name = "versionNumber")
    val versionNumber: String,

    @ColumnInfo(name = "apiLevel")
    val apiLevel: Int,
)
