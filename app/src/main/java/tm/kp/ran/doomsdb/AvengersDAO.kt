package tm.kp.ran.doomsdb

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query

@Dao
interface AvengersDAO {

    @Insert
    suspend fun insertNewAvengers(avengers: Avengers) // paused and resume // co routine


    @Query("select AvengerSP from Avengers where AvengerName = :avName")
    suspend fun getASP(avName: String): String?   // ? = can be null when no Avenger has that name


    @Query("SELECT * FROM Avengers")
    suspend fun getAllAvengers(): List<Avengers>

}