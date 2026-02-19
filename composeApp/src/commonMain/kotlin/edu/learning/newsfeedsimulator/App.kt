package edu.learning.newsfeedsimulator

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.launch

@Composable
fun App() {
    // Instance NewsViewModel yang akan dibagikan di seluruh aplikasi KMP
    val newsViewModel = remember { NewsViewModel() }
    NewsFeedScreen(newsViewModel)
}

@Composable
fun NewsFeedScreen(newsViewModel: NewsViewModel) {
    val filteredNews by newsViewModel.filteredNews.collectAsState(initial = "Menunggu berita teknologi...")
    val readCount by newsViewModel.readCount.collectAsState()
    val coroutineScope = rememberCoroutineScope()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .safeContentPadding()
    ) {
        Text(text = "Berita Teknologi Terkini")
        Text(text = filteredNews)
        Spacer(modifier = Modifier.height(16.dp))
        Text(text = "Berita yang sudah dibaca: $readCount")
        Button(onClick = { 
            newsViewModel.incrementReadCount()
            coroutineScope.launch {
                // Contoh penggunaan fetchNewsDetails. Di aplikasi nyata, Anda akan menggunakan objek News yang sebenarnya.
                val dummyNews = News(0, "", "", "")
                val details = newsViewModel.fetchNewsDetails(dummyNews)
                println(details)
            }
        }) {
            Text("Tandai sebagai sudah dibaca & Ambil Detail")
        }
    }
}
