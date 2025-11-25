package com.example.marsphotos.network

import kotlinx.serialization.Serializable
import kotlinx.serialization.SerialName


@SerialName(value = "img_src")
data class MarsPhoto (
    val imgSrc: String,

    val id: String
)