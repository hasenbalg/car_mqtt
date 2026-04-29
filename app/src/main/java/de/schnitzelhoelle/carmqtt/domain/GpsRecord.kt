package de.schnitzelhoelle.carmqtt.domain

import kotlin.time.ExperimentalTime
import kotlin.time.Instant


data class GpsRecord @OptIn(ExperimentalTime::class) constructor(
    val id: Int,
    val latitude: Double,
    val longitude: Double,
    val altitude: Double,
    val createdAt: Instant,
    val sentAt: Instant?
) {
    @OptIn(ExperimentalTime::class)
    fun isNotSent(): Boolean {
        return sentAt == null
    }
}
