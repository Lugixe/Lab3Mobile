package ru.mobile.mob3lab

import java.io.Serializable

data class Tip(
    val dayNumber: Int,
    val titleRes: Int,
    val shortDescRes: Int,
    val fullDescRes: Int,
    val imageRes: Int
) : Serializable