package com.example.everysinglecatapp.data

import com.example.everysinglecatapp.data.local.CatEntity
import com.example.everysinglecatapp.data.remote.CatDto
import com.example.everysinglecatapp.data.remote.CatDetailsDto
import com.example.everysinglecatapp.domain.model.Cat
import com.example.everysinglecatapp.domain.model.CatDetails

fun CatDto.toCatEntity(): CatEntity {
    return CatEntity(
        idApi = this.id,
        name = this.name,
        temperament = this.temperament,
        origin = this.origin,
        description = this.description,
        lifeSpan = this.life_span,
        imageUrl = this.image?.url
    )
}

fun CatEntity.toCat(): Cat {
    return Cat(
        id = id,
        idApi = idApi,
        name = name,
        temperament = temperament,
        origin = origin,
        description = description,
        lifeSpan = lifeSpan,
        imageUrl = imageUrl
    )
}

fun CatDetailsDto.toCatDetails(): CatDetails {
    return CatDetails(
        name = name,
        lifeSpan = life_span,
        temperament = temperament,
        origin = origin,
        description = description,
        breedGroup = breedGroup,
        history = history,
        weight = weight.metric,
        height = height.metric,
        image = image.url
    )
}
