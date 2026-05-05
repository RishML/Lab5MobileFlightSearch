package com.example.lab5flightsearch.data.local.dao

import androidx.room.Dao
import androidx.room.Query
import com.example.lab5flightsearch.data.local.entity.AirportEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface AirportDao {

    @Query(
        """
    select *
    from airport
    where iata_code like :query || '%'
        or lower(name) like lower(:query) || '%'
        or lower(name) like '% ' || lower(:query) || '%'
    order by passengers desc
    """
    )
    fun searchAirports(query: String): Flow<List<AirportEntity>>

    @Query(
        """
        select *
        from airport
        where iata_code = :iataCode
        limit 1
        """
    )
    fun getAirportByCode(iataCode: String): Flow<AirportEntity?>

    @Query(
        """
        select *
        from airport
        where iata_code != :departureCode
        order by passengers desc
        """
    )
    fun getDestinationAirports(departureCode: String): Flow<List<AirportEntity>>
}