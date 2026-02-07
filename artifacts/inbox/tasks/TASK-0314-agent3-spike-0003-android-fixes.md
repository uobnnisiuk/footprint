# TASK-0314-agent3-spike-0003-android-fixes

## 目的（SR）
SPIKE-0003 の Android 側 Blocker/High を最小diffで解消し、iOS-Android 実測が成立する状態にする。

## 根拠（レビュー）
- [Blocker] Service UUID 不一致 → iOS-Android 検出不能
- [High] Runtime Permission の非同期と Service 起動の競合 → SecurityException/計測失敗が起き得る
- [High] Bluetooth OFF 等の状態変化がログに残らない（計測失敗と区別不能）
（docs/reviewes/REVIEW-SPIKE-0003.md）

## 変更範囲（Diff最小 / spike内のみ）
- 対象は `spikes/spike-0003/android/FootprintBleSpike/**` のみ
- SSOT / ci.sh 変更禁止

## 必須修正
1) Service UUID を iOS 側カスタムUUID（`6A8F0C6C-5ED6-4D2D-9EAD-1CC1E7E4F3A1`）へ統一
- `BleConstants.kt` の UUID を上記へ変更
- 16bit UUID 空間（0000fdde...）は使わない

2) Permission 許可完了後に Service を起動する
- ensurePermissions() の直後に startService しない
- 権限が揃ったことを確認してから Start Service を有効化/起動
- 権限不足時は UI に明示し、ログにも `event_type: "permission_missing"` を残す（最小でOK）

3) Bluetooth状態変化の検知をログ化（最小）
- Service実行中に Bluetooth が OFF になったら `event_type: "bluetooth_off"` をログ
- 可能なら復帰時もログ（"bluetooth_on"）

## 出力（必須）
- `artifacts/runs/TASK-0314-agent3-spike-0003-android-fixes.out.md`
  - UUID変更点
  - 権限フローの修正点
  - Bluetooth OFF時のログ挙動
  - 実機確認手順

## 受け入れ（TST）
- iOSと同一 UUID を advertise/scan している
- 権限未許可のまま Service が起動しない
- Bluetooth OFF がログに残る

