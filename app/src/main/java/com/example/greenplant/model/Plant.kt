package com.example.greenplant.model

data class Plant(
    val id: Int?,
    val treeName: String?,
    val treeShortDesc: String?,
    val available: Boolean?,
    val amount: Double?,
    val age: Int?,
    val treeLongDesc: String?,
    val favorite: Boolean?,
    val reqStatus: Int?,
    val imageUrl: String?
)