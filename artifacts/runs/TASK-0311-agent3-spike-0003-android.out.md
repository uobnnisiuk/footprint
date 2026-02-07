# TASK-0311 agent3 spike-0003 android

## Build / run
1. Open `spikes/spike-0003/android/FootprintBleSpike` in Android Studio.
2. Sync Gradle, connect a physical device, and Run.
3. In the app, tap "Start Service" before starting a trial.

## Notes
- Enable Bluetooth; grant Nearby Devices/Bluetooth permissions if prompted.
- Use Device Role alpha/beta and set proximity_tag/distance_m_tag per the runbook.
- For BG-LOCK trials, lock the screen without swiping away the app.

## Log collection
- Tap "Share Logs" and save the exported `ble_spike.jsonl`.
- Rename with `os-role-condition-date` (example: `android-alpha-room-2025-02-06.jsonl`).
