package tm.kp.ran.doomsdb

import androidx.room.Dao
import androidx.room.Insert

@Dao
interface AvengersDAO {

    @Insert
    suspend fun insertNewAvengers(avengers: Avengers) // paused and resume // co routine
}