package tm.kp.ran.doomsdb

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query

@Dao
interface AvengersDAO {

    @Insert
    suspend fun insertNewAvengers(avengers: Avengers) // paused and resume // co routine

    @Query("SELECT * FROM Avengers")  // read every row from the Avengers table
    suspend fun getAllAvengers(): List<Avengers>
}
