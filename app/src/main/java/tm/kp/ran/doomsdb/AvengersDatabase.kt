package tm.kp.ran.doomsdb

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(entities = [Avengers::class], version = 1)
abstract class AvengersDatabase : RoomDatabase() {
    abstract fun avengersdao(): AvengersDAO
}