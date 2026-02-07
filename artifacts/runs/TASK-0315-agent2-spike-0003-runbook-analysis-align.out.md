Aligned the runbook tags and analysis grouping so iOS/Android comparisons line up, and refreshed the run logs with concise build/log instructions.

- Runbook proximity_tag is now room/floor/building for both OSes in `spikes/spike-0003/runbook.md`.
- `spikes/spike-0003/analysis/summarize.py` now normalizes app_state so Android `service` groups with `background`, and keeps `app_state_raw` in the CSV.
- Added alignment notes in `artifacts/runs/SPIKE-0003-sustained-proximity.out.md`.
- Rewrote the missing/insufficient run logs with build/run/log-collection steps in `artifacts/runs/TASK-0310-agent2-spike-0003-ios.out.md` and `artifacts/runs/TASK-0311-agent3-spike-0003-android.out.md`.
- Logged this task in `artifacts/runs/TASK-0315-agent2-spike-0003-runbook-analysis-align.out.md`.

Tests not run (doc/script changes only).

If you want to validate quickly, you can:
1) Run `python3 spikes/spike-0003/analysis/summarize.py --demo` to confirm grouping output.
2) Re-run against real logs to regenerate `spikes/spike-0003/analysis/out/summary.md` with the normalized app_state.