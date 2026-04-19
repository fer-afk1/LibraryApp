package screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import com.example.libraryapp.books
import androidx.compose.material3.ColorScheme

@Composable
fun BookDetailScreen(
    id: Int
){
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
        modifier = Modifier
            .fillMaxWidth()
    ) {
        //voy a emular que hago una peticion a una API /DB
        //muy importante
        val book = books.firstOrNull { b -> b.id == id }
        val colors = MaterialTheme.colorScheme

        //con ciclo for
        //var bookFor : Book? = null
       // for (b in books){
       //     if(b.id == id) {
       //         bookFor = b
       //     }
       // }

        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier
                .fillMaxWidth()
                .height(350.dp)
                .clip(RoundedCornerShape(bottomStart = 75.dp))
                .background(colors.primary)
        ) {
            AsyncImage(
                model = book?.image,
                contentDescription = book?.title,
                modifier = Modifier.size(200.dp)
            )
            Text(
                text = book?.title ?: "Sin titulo",
                color = colors.onPrimary,
                modifier = Modifier.align(Alignment.BottomCenter).padding(bottom = 40.dp)
            )
            Text(
                text = book?.author ?: "Sin autor",
                color = colors.onPrimary,
                modifier = Modifier.align(Alignment.BottomCenter).padding(bottom = 20.dp)
            )
        }
            //Text("hola $id")



    }
}

