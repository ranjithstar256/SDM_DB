package tm.kp.ran.doomsdb

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.room.Room
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        // Build the database ONCE here (not inside setContent, which runs again on every recomposition)
        val db = Room.databaseBuilder(
            applicationContext,
            AvengersDatabase::class.java,
            "AvengersDB.db"
        ).build()

        setContent {
            Scaffold { innerPadding ->
                Column(modifier = Modifier.padding(innerPadding)) {
                    saveAnvengers(db)
                    AvengersListScreen(db)
                }
            }
        }
    }

    @Composable
    fun saveAnvengers(db: AvengersDatabase) {

        val avenger = Avengers(
            0,
            "IronMan",
            "USA",
            "Technology"
        )


        val scope = rememberCoroutineScope()

        LaunchedEffect(Unit) {
            scope.launch {
                db.avengersdao().insertNewAvengers(avenger)
            }
        }
    }

    @Composable
    fun AvengersListScreen(db: AvengersDatabase) {

        // the list shown on screen; starts empty
        val avengersList = remember { mutableStateOf(listOf<Avengers>()) }

        val scope = rememberCoroutineScope()

        Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {

            Button(
                onClick = {
                    scope.launch {
                        // read all rows from Room and put them into the state -> UI updates
                        avengersList.value = db.avengersdao().getAllAvengers()
                    }
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Get All")
            }

            LazyColumn {
                items(avengersList.value) { avenger ->
                    AvengerRow(avenger)
                }
            }
        }
    }

    @Composable
    fun AvengerRow(avenger: Avengers) {
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 6.dp)
        ) {
            Column(modifier = Modifier.padding(12.dp)) {
                Text(
                    text = "${avenger.itemId}. ${avenger.AvengerName}",
                    style = MaterialTheme.typography.titleMedium
                )
                Text("Location: ${avenger.AvengerLocation}")
                Text("Special Power: ${avenger.AvengerSP}")
            }
        }
    }
}
