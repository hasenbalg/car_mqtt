package de.schnitzelhoelle.carmqtt.domain

import kotlin.time.ExperimentalTime
import kotlin.time.Instant

@OptIn(ExperimentalTime::class)
interface IGpsRecordRepo {
    fun create(latitude: Double, longitude: Double, altitude: Double): GpsRecord
    fun findNotSent():List<GpsRecord>
    fun updateSentStatus(recordId: Int, dateTime: Instant): GpsRecord
    fun delete(recordId: Int): Int
}

class GpsRecordNotFoundException(msg: String) : RuntimeException(msg) {}