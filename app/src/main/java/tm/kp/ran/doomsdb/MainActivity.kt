package tm.kp.ran.doomsdb

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.rememberCoroutineScope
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
}
