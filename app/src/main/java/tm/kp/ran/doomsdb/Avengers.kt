package tm.kp.ran.doomsdb

import androidx.room.Entity
import androidx.room.ColumnInfo
import androidx.room.PrimaryKey


@Entity(tableName = "Avengers")  // table name
data class Avengers (

    @PrimaryKey(autoGenerate = true)
    var itemId: Int = 0,

    @ColumnInfo(name = "AvengerName")  // column name 1
    var AvengerName : String,


    @ColumnInfo(name = "AvengerLocation")  // column name 2
    var AvengerLocation : String,


    @ColumnInfo(name = "AvengerSP")  // column name 3
    var AvengerSP : String

// create table Temple (TempleName TEXT, Location TEXT, MainGod TEXT, PRIMARY KEY(itemId)

)