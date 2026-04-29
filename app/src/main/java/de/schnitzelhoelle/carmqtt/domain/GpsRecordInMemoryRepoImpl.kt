package de.schnitzelhoelle.carmqtt.domain

import kotlin.random.Random
import kotlin.time.Clock
import kotlin.time.ExperimentalTime
import kotlin.time.Instant

@OptIn(ExperimentalTime::class)
class GpsRecordInMemoryRepoImpl : IGpsRecordRepo {

    private val data = mutableListOf(
        generateRecord(1, Random.nextDouble(), Random.nextDouble(), Random.nextDouble()),
        generateRecord(2, Random.nextDouble(), Random.nextDouble(), Random.nextDouble()),
        generateRecord(3, Random.nextDouble(), Random.nextDouble(), Random.nextDouble()),
        generateRecord(4, Random.nextDouble(), Random.nextDouble(), Random.nextDouble()),
        generateRecord(5, Random.nextDouble(), Random.nextDouble(), Random.nextDouble()),
        generateRecord(6, Random.nextDouble(), Random.nextDouble(), Random.nextDouble()),
        generateRecord(7, Random.nextDouble(), Random.nextDouble(), Random.nextDouble()),
    )

    override fun create(
        latitude: Double,
        longitude: Double,
        altitude: Double
    ): GpsRecord {
        val newRecord = generateRecord(data.last().id + 1, latitude, longitude, altitude)
        data.add(newRecord)
        return newRecord
    }

    override fun findNotSent(): List<GpsRecord> {
        val result = mutableListOf<GpsRecord>()
        for (i in data) {
            if (i.isNotSent()) {
                result.add(i)
            }
        }
        return result.toList()
    }

    override fun updateSentStatus(recordId: Int, dateTime: Instant): GpsRecord {
        val record = data.find { (id, _, _, _, _, _) -> id == recordId }
        if (data.remove(record)) {
            val newRecord = GpsRecord(
                id = record!!.id,
                latitude = record.latitude,
                longitude = record.longitude,
                altitude = record.altitude,
                createdAt = record.createdAt,
                sentAt = dateTime
            )
            data.add(newRecord)
            return newRecord
        } else {
            throw GpsRecordNotFoundException("Cannot find GpsRecord with id $recordId")
        }

    }

    override fun delete(recordId: Int): Int {
        val record = data.find { (id, _, _, _, _, _) -> id == recordId }
        if (data.remove(record))
            return recordId
        else
            throw GpsRecordNotFoundException("Cannot find GpsRecord with id $recordId")
    }

    fun generateRecord(id: Int, latitude: Double, longitude: Double, altitude: Double): GpsRecord {
        val currentInstant = Clock.System.now()
        return GpsRecord(
            id,
            latitude,
            longitude,
            altitude,
            currentInstant,
            null
        )
    }
}


