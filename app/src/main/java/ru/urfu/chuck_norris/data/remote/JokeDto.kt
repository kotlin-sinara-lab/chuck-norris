package ru.urfu.chuck_norris.data.remote

import com.google.gson.annotations.SerializedName

data class JokeDto(
    @SerializedName("joke")
    val joke: String
)

