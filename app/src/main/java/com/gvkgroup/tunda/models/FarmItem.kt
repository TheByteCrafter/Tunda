package com.gvkgroup.tunda.models

import kotlin.uuid.ExperimentalUuidApi
import kotlin.uuid.Uuid

data class FarmItem @OptIn(ExperimentalUuidApi::class) constructor(
    val id: Uuid,
    val title: String,
    val location: String,
    val price: Double,
    val icon: Int,
)