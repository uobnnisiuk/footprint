package com.footprint.ble.spike

import java.util.UUID

object BleConstants {
    val SERVICE_UUID: UUID = UUID.fromString("6A8F0C6C-5ED6-4D2D-9EAD-1CC1E7E4F3A1")
    const val NOTIFICATION_CHANNEL_ID = "ble_spike_channel"
    const val NOTIFICATION_ID = 1103
}
