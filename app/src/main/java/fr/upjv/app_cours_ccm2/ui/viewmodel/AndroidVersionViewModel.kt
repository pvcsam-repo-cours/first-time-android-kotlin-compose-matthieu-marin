package fr.upjv.app_cours_ccm2.ui.viewmodel

import androidx.compose.ui.graphics.Color
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import fr.upjv.app_cours_ccm2.data.model.AndroidVersionModelData
import fr.upjv.app_cours_ccm2.ui.model.ItemUi
import fr.upjv.app_cours_ccm2.data.repository.AndroidVersionRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collect
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import kotlin.collections.emptyList
import kotlin.random.Random

class AndroidVersionViewModel : ViewModel() {

    private val _androidVersionList = MutableStateFlow<List<ItemUi>>(emptyList())

    val androidVersionList: StateFlow<List<ItemUi>> get() = _androidVersionList.asStateFlow()
    val andVerRepo = AndroidVersionRepository();

    init {
        loadAndroidVersions()
    }

    private fun getColorForVersion(versionName: String): Color {
        return when (versionName) {
            "HoneyComb" -> Color(0xFFFFB300)
            "Ice Cream Sandwich" -> Color(0xFFB3E5FC)
            "Jelly Bean" -> Color(0xFFC5E1A5)
            "Kitkat" -> Color(0xFF795548)
            "Lollipop" -> Color(0xFFE91E63)
            "Marshmallow" -> Color(0xFFFFF9C4)
            "Nougat" -> Color(0xFFBCAAA4)
            "Oreo" -> Color(0xFF424242)
            else -> Color.LightGray
        }
    }

    private fun loadAndroidVersions() {
        viewModelScope.launch(Dispatchers.IO) {
            andVerRepo.selectAllAndroidVersion()
                .map { androidObjectEntities: List<AndroidVersionModelData> ->
                    androidObjectEntities
                        .groupBy { androidModelData -> androidModelData.versionName }
                        .flatMap { (versionName, itemsOfGroup) ->
                            buildList {
                                add(ItemUi.Header(
                                    versionName = versionName,
                                    color = getColorForVersion(versionName)
                                ))
                                addAll(itemsOfGroup.map { each ->
                                    ItemUi.Item(each.versionName, each.versionNumber)
                                })
                            }
                        }
                }
                .collect { list ->
                    _androidVersionList.value = list
                }
        }
    }

    fun insertAndroidVersion() {
        viewModelScope.launch(Dispatchers.IO) {
            val versionNames = listOf(
                "HoneyComb",
                "Ice Cream Sandwich",
                "Jelly Bean",
                "Kitkat",
                "Lollipop",
                "Marshmallow",
                "Nougat",
                "Oreo"
            )
            val randomVersionName = versionNames.random()
            val randomMajor = Random.nextInt(1, 15)
            val randomMinor = Random.nextInt(0, 10)
            val randomApiLevel = Random.nextInt(1, 35)
            andVerRepo.insertAndroidVersion(
                AndroidVersionModelData(
                    versionName = randomVersionName,
                    versionNumber = "$randomMajor.$randomMinor",
                    apiLevel = randomApiLevel
                )
            )
        }
    }

    fun deleteAllAndroidVersion() {
        viewModelScope.launch(Dispatchers.IO) {
            andVerRepo.deleteAllAndroidVersion()
            // La liste se mettra à jour automatiquement via le Flow
        }
    }


}
