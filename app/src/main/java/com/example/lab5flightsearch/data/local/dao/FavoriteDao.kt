package com.example.lab5flightsearch.data.local.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.lab5flightsearch.data.local.entity.FavoriteEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface FavoriteDao {

    @Query(
        """
        select *
        from favorite
        order by departure_code, destination_code
        """
    )
    fun getFavorites(): Flow<List<FavoriteEntity>>

    @Query(
        """
        select *
        from favorite
        where departure_code = :departureCode
            and destination_code = :destinationCode
        limit 1
        """
    )
    fun getFavorite(
        departureCode: String,
        destinationCode: String
    ): Flow<FavoriteEntity?>

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertFavorite(favorite: FavoriteEntity)

    @Query(
        """
        delete from favorite
        where departure_code = :departureCode
            and destination_code = :destinationCode
        """
    )
    suspend fun deleteFavorite(
        departureCode: String,
        destinationCode: String
    )
}