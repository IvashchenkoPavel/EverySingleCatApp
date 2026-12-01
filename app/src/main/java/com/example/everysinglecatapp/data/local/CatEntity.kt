package com.example.everysinglecatapp.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "cats")
class CatEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int? = null,
    val idApi: String,
    val name: String,
    val temperament: String?,
    val origin: String?,
    val description: String?,
    val lifeSpan: String?,
    val imageUrl: String?
)