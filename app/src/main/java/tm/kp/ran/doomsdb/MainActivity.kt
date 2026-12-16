package tm.kp.ran.doomsdb

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.room.Query
import androidx.room.Room
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {

            val db = Room.databaseBuilder(
                applicationContext,
                AvengersDatabase::class.java,
                "AvengersDB.db"
            ).build()

            saveAnvengers(db)

        }
    }

    @Composable
    fun saveAnvengers(db: AvengersDatabase) {

        val scope = rememberCoroutineScope()

        var Aname by remember { mutableStateOf("") }
        var ALoc by remember { mutableStateOf("") }
        var ASP by remember { mutableStateOf("") }
        var result by remember { mutableStateOf("") }

        var alldata by remember { mutableStateOf(listOf<Avengers>()) }

        Column(verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.fillMaxSize()) {
            TextField(Aname, placeholder = {
                Text("Enter Avenger Name")
            }, onValueChange = {
                Aname= it
            })
            TextField(ALoc, placeholder = {
                Text("Enter Avenger Location")
            }, onValueChange = {
                ALoc= it
            })
            TextField(ASP, placeholder = {
                Text("Enter Avenger SP")
            }, onValueChange = {
                ASP= it
            })
            Button({
                val avenger = Avengers(
                    0,
                    Aname,
                    ALoc,
                    ASP
                )

                    scope.launch {
                        db.avengersdao().insertNewAvengers(avenger)
                    }





            }) {
                Text("Save Avenger")
            }
            Button({


                    scope.launch {
                     result=   db.avengersdao().getASP(Aname) ?: "Not found"
                    }

            }) {
                Text("get ASP")
            }
            Text(result)

            LazyColumn {
                items(alldata) { avenger ->
                    Text("${avenger.AvengerName} - ${avenger.AvengerLocation} - ${avenger.AvengerSP}")
                }
            }
        }


        Button({
            scope.launch {
                alldata = db.avengersdao().getAllAvengers()
            }

        }) {
            Text("Get all data")
        }

    }
}
