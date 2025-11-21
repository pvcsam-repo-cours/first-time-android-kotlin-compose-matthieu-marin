package fr.upjv.app_cours_ccm2.ui.model

import androidx.compose.ui.graphics.Color

sealed interface ItemUi {
    data class Item(
        val versionName: String,
        val versionNumber: String,
    ) : ItemUi

    data class Header(
        val color: Color,
        val versionName: String
    ) : ItemUi
}

fun getHeaderColorForItem(list: List<ItemUi>, item: ItemUi.Item): Color {
    var currentColor = Color.LightGray
    val itemIndex = list.indexOf(item)
    
    for (i in itemIndex downTo 0) {
        val element = list[i]
        if (element is ItemUi.Header) {
            currentColor = element.color
            break
        }
    }
    return currentColor
}

