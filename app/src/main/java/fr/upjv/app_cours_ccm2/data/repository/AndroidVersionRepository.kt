package fr.upjv.app_cours_ccm2.data.repository

import fr.upjv.app_cours_ccm2.architecture.CustomApplication
import fr.upjv.app_cours_ccm2.data.local.model.AndroidVersionEntity
import fr.upjv.app_cours_ccm2.data.mapping.toDataObject
import fr.upjv.app_cours_ccm2.data.mapping.toRoomObject
import fr.upjv.app_cours_ccm2.data.model.AndroidVersionModelData
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class AndroidVersionRepository {

    private val androidVersionDao = CustomApplication.instance.applicationDatabase.androidVersionDao()


    fun selectAllAndroidVersion(): Flow<List<AndroidVersionModelData>> {
        return androidVersionDao.selectAll().map { androidVersionEntity: List<AndroidVersionEntity> ->
            androidVersionEntity.toDataObject()
        }
    }


    suspend fun insertAndroidVersion(myAndroidModelData: AndroidVersionModelData) {
        androidVersionDao.insert(myAndroidModelData.toRoomObject())
    }

    suspend fun deleteAllAndroidVersion() {
        androidVersionDao.deleteAll()
    }

}
