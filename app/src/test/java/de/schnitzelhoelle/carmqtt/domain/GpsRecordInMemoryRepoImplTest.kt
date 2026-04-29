package de.schnitzelhoelle.carmqtt.domain

import org.junit.jupiter.api.Assertions.*
import kotlin.test.assertFailsWith
import kotlin.time.ExperimentalTime
import kotlin.time.Instant

@OptIn(ExperimentalTime::class)
class GpsRecordInMemoryRepoImplTest {

    lateinit var gpsRecordInMemoryRepoImpl: GpsRecordInMemoryRepoImpl

    @org.junit.jupiter.api.BeforeEach
    fun setUp() {
        gpsRecordInMemoryRepoImpl = GpsRecordInMemoryRepoImpl()
    }

    @org.junit.jupiter.api.Test
    fun create() {
        val result = gpsRecordInMemoryRepoImpl.create(10.0, 11.1, 12.12)
        assertEquals(8, result.id)
    }

    @org.junit.jupiter.api.Test
    fun findNotSent_found() {
        val result = gpsRecordInMemoryRepoImpl.findNotSent()
        assertEquals(7, result.size)
    }

    @org.junit.jupiter.api.Test
    fun findNotSent_foundLess() {
        gpsRecordInMemoryRepoImpl.updateSentStatus(1, Instant.fromEpochSeconds(999_999))
        val result = gpsRecordInMemoryRepoImpl.findNotSent()
        assertEquals(6, result.size)
    }

    @org.junit.jupiter.api.Test
    fun findNotSent_notFound() {
        gpsRecordInMemoryRepoImpl.delete(1)
        gpsRecordInMemoryRepoImpl.delete(2)
        gpsRecordInMemoryRepoImpl.delete(3)
        gpsRecordInMemoryRepoImpl.delete(4)
        gpsRecordInMemoryRepoImpl.delete(5)
        gpsRecordInMemoryRepoImpl.delete(6)
        gpsRecordInMemoryRepoImpl.delete(7)
        val result = gpsRecordInMemoryRepoImpl.findNotSent()
        assertEquals(0, result.size)
    }

    @OptIn(ExperimentalTime::class)
    @org.junit.jupiter.api.Test
    fun updateSentStatus_found() {
        val result = gpsRecordInMemoryRepoImpl.updateSentStatus(1, Instant.fromEpochSeconds(999_999))
        assertFalse { result.isNotSent() }
        assertEquals(999999, result.sentAt!!.epochSeconds)
    }

    @OptIn(ExperimentalTime::class)
    @org.junit.jupiter.api.Test
    fun updateSentStatus_notFound() {
        val result = gpsRecordInMemoryRepoImpl.updateSentStatus(1, Instant.fromEpochSeconds(999_999))
        assertFalse { result.isNotSent() }
        assertEquals(999999, result.sentAt!!.epochSeconds)

        assertFailsWith<GpsRecordNotFoundException>(
            message = "Cannot find GpsRecord with id 77",
            block = {
                gpsRecordInMemoryRepoImpl.updateSentStatus(77, Instant.fromEpochSeconds(999_999))
            }
        )
    }

    @org.junit.jupiter.api.Test
    fun delete_found() {
        val resultId = gpsRecordInMemoryRepoImpl.delete(7)
        assertEquals(7, resultId)
    }

    @org.junit.jupiter.api.Test
    fun delete_notFound() {
        assertFailsWith<GpsRecordNotFoundException>(
            message = "Cannot find GpsRecord with id 77",
            block = {
                gpsRecordInMemoryRepoImpl.delete(77)
            }
        )
    }

}