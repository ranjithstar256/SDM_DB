# SDM_DB

A simple Android project (Kotlin + Jetpack Compose) for teaching **Room database basics**.

- `Avengers.kt`: the `@Entity` (table)
- `AvengersDAO.kt`: the `@Dao` with an `@Insert` function
- `AvengersDatabase.kt`: the `@Database` class
- `MainActivity.kt`: builds the database and inserts one row

## Room setup on new projects (AGP 9+)

Use **KSP** for Room, not kapt. kapt doesn't work with Android Gradle Plugin 9.
See [Room_Setup_Steps.pdf](Room_Setup_Steps.pdf) for the step-by-step setup.

Versions used: Room 2.8.5, KSP 2.3.15, AGP 9.5.3.
