# TASK-0310 agent2 spike-0003 ios

## Build / run
1. Open `spikes/spike-0003/ios/FootprintBleSpike/FootprintBleSpike.xcodeproj` in Xcode.
2. Select a physical iOS device and set signing.
3. Build and run the app on the device.

## Notes
- Enable Bluetooth on the device.
- Keep the app running; lock the screen instead of force-quitting for BG-LOCK trials.
- Use Device Role A/B and set proximity_tag/distance_m_tag per the runbook.

## Log collection
- Tap "Share Logs" and save the exported `ble_spike.jsonl`.
- Rename with `os-role-condition-date` (example: `ios-A-room-2025-02-06.jsonl`).
