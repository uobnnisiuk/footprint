Aligned the Android spike with the iOS UUID, gated service start on confirmed permissions with explicit logging, and added Bluetooth state change logging to make OFF/ON transitions observable.

- Updated the service UUID to the iOS custom value in `spikes/spike-0003/android/FootprintBleSpike/app/src/main/java/com/footprint/ble/spike/BleConstants.kt` so advertise/scan are compatible.
- Gated service start on confirmed permissions and log `permission_missing` when insufficient in `spikes/spike-0003/android/FootprintBleSpike/app/src/main/java/com/footprint/ble/spike/MainActivity.kt`.
- Logged Bluetooth OFF/ON transitions (plus OFF-at-start) in `spikes/spike-0003/android/FootprintBleSpike/app/src/main/java/com/footprint/ble/spike/BleForegroundService.kt` to distinguish state loss from other failures.
- Wrote the required run notes in `artifacts/runs/TASK-0314-agent3-spike-0003-android-fixes.out.md`.

Tests not run (spike task; not requested).

Next steps you may want:
1) Follow the device verification steps in `artifacts/runs/TASK-0314-agent3-spike-0003-android-fixes.out.md`.
2) Share logs if any iOS↔Android detection gaps remain.