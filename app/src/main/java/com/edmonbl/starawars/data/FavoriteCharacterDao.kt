package com.edmonbl.starawars.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.edmonbl.starawars.model.FavoritePokemon
import kotlinx.coroutines.flow.Flow

@Dao
interface FavoriteCharacterDao {
    @Query("SELECT * FROM favorite_pokemon ORDER BY name ASC")
    fun getAllFavorites(): Flow<List<FavoritePokemon>>

    @Query("SELECT * FROM favorite_pokemon WHERE id = :id")
    suspend fun getFavoriteById(id: Int): FavoritePokemon?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertFavorite(favorite: FavoritePokemon)

    @Delete
    suspend fun deleteFavorite(favorite: FavoritePokemon)

    @Query("DELETE FROM favorite_pokemon WHERE id = :id")
    suspend fun deleteFavoriteById(id: Int)
}

