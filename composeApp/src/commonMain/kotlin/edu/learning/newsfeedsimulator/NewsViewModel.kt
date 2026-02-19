package edu.learning.newsfeedsimulator

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.async
import kotlinx.coroutines.cancel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.filter
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map

data class News(val id: Int, val title: String, val category: String, val content: String)

class NewsViewModel {
    // Membuat CoroutineScope untuk ViewModel ini agar bisa dibagikan di KMP
    private val viewModelScope = CoroutineScope(SupervisorJob() + Dispatchers.Main)

    private val _newsFlow = flow {
        var id = 1
        while (true) {
            val news = News(id, "Berita ke-$id", if (id % 2 == 0) "Teknologi" else "Umum", "Ini adalah konten berita ke-$id")
            emit(news)
            delay(2000)
            id++
        }
    }

    val filteredNews = _newsFlow
        .filter { it.category == "Teknologi" }
        .map { "Judul: ${it.title}\nKategori: ${it.category}" }
        .catch { e -> emit("Error: ${e.message}") }

    private val _readCount = MutableStateFlow(0)
    val readCount: StateFlow<Int> = _readCount.asStateFlow()

    fun incrementReadCount() {
        _readCount.value++
    }

    suspend fun fetchNewsDetails(news: News): String = viewModelScope.async(Dispatchers.IO) {
        // Simulasi pengambilan detail berita dari jaringan
        delay(1000)
        "Detail untuk: ${news.content}"
    }.await()

    // Fungsi untuk membatalkan scope ketika ViewModel tidak lagi digunakan
    fun onClear() {
        viewModelScope.cancel()
    }
}
