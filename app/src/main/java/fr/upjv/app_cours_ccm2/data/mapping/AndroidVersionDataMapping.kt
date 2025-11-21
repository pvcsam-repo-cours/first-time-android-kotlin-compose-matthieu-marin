package fr.upjv.app_cours_ccm2.data.mapping

import fr.upjv.app_cours_ccm2.data.local.model.AndroidVersionEntity
import fr.upjv.app_cours_ccm2.data.model.AndroidVersionModelData

fun AndroidVersionModelData.toRoomObject(): AndroidVersionEntity {
    return AndroidVersionEntity(
        versionName = versionName,
        versionNumber = versionNumber,
        apiLevel =apiLevel,
    )
}


fun List<AndroidVersionEntity>.toDataObject(): List<AndroidVersionModelData> {
    return this.map { eachItem ->
        AndroidVersionModelData(
            versionName = eachItem.versionName,
            versionNumber = eachItem.versionNumber,
            apiLevel = eachItem.apiLevel
        )
    }
}
