package ru.urfu.chuck_norris.data.repository

import kotlinx.coroutines.flow.Flow
import ru.urfu.chuck_norris.data.local.JokeDao
import ru.urfu.chuck_norris.data.local.JokeEntity
import ru.urfu.chuck_norris.data.remote.ChuckNorrisApi
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class JokesRepository @Inject constructor(
    private val api: ChuckNorrisApi,
    private val dao: JokeDao
) {
    val allJokes: Flow<List<JokeEntity>> = dao.getAllJokes()

    suspend fun fetchAndSaveJoke(apiKey: String) {
        val response = api.getJoke(apiKey)
        val jokeText = response.joke
        if (jokeText.isNotBlank()) {
            dao.insertJoke(JokeEntity(text = jokeText))
        }
    }

    suspend fun deleteJoke(joke: JokeEntity) {
        dao.deleteJoke(joke)
    }
}


