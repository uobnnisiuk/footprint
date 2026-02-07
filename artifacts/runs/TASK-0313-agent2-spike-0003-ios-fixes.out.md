Updated the iOS spike BLE manager to centralize the Service UUID, implement CoreBluetooth state restoration with JSONL logging, and gate scan/advertise to Trial-only flow. Main changes are in `spikes/spike-0003/ios/FootprintBleSpike/FootprintBleSpike/BleManager.swift` and the run log is in `artifacts/runs/TASK-0313-agent2-spike-0003-ios-fixes.out.md`.

- `spikes/spike-0003/ios/FootprintBleSpike/FootprintBleSpike/BleManager.swift`: added `BleConstants` as the single Service UUID source, used everywhere (scan/advertise/service add).
- `spikes/spike-0003/ios/FootprintBleSpike/FootprintBleSpike/BleManager.swift`: implemented `willRestoreState` for central/peripheral; logs `event_type: "restore"` and resumes scan/advertise.
- `spikes/spike-0003/ios/FootprintBleSpike/FootprintBleSpike/BleManager.swift`: removed auto scan/advertise on `poweredOn`, and wired Start/End Trial to start/stop scan/advertise.
- `artifacts/runs/TASK-0313-agent2-spike-0003-ios-fixes.out.md`: recorded change list and device verification steps (FG -> BG-LOCK -> BG-LPM).

Tests/builds not run here (requires Xcode + device signing).

Next steps you can take:
1) Run the device verification flow listed in `artifacts/runs/TASK-0313-agent2-spike-0003-ios-fixes.out.md`.
2) Update Android to use the same Service UUID (if not already aligned).