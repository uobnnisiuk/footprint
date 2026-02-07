# TASK-0313-agent2-spike-0003-ios-fixes

## 目的（SR）
SPIKE-0003 の iOS 側 Blocker/High を最小diffで解消し、iOS-Android 実測が成立する状態にする。

## 根拠（レビュー）
- [Blocker] Service UUID 不一致（iOS: 6A8F... / Android: 0000fdde...）→ クロス検出不能
- [High] willRestoreState() 未実装（長時間BG計測でkill時に復元不能）
- [High] Trial外でもスキャン常時稼働（電池評価にノイズ）
（docs/reviewes/REVIEW-SPIKE-0003.md）

## 変更範囲（Diff最小 / spike内のみ）
- 対象は `spikes/spike-0003/ios/FootprintBleSpike/**` のみ
- SSOT / ci.sh 変更禁止

## 必須修正
1) Service UUID を Android 側と統一できる値に固定
- iOS 側の既存カスタムUUID（6A8F0C6C-...）を SSOT とし、Android側をこれに合わせる前提で iOS は変更不要なら据え置き
- ただし「共通定数」として 1箇所に集約し、将来の不一致を防ぐ（例: BleManager.swift 冒頭の定数のみ）

2) CoreBluetooth State Restoration の実装
- `willRestoreState()` delegate を実装し、復元時に「scan/advertise の再開」と「復元が起きたことのログ」を残す
- ログは jsonl へ `event_type: "restore"` などで追記（既存ログ形式に合わせる）

3) Trial外の scan/advertise を停止
- poweredOn で即scan開始をやめ、Trial開始（Start Trial）時に scan/advertise を開始する
- Trial終了（End Trial）で scan/advertise を停止する
- これにより電池評価のノイズを減らす

## 出力（必須）
- `artifacts/runs/TASK-0313-agent2-spike-0003-ios-fixes.out.md`
  - 変更点（UUID/restore/scan制御）
  - iOSでの確認手順（FG→BG-LOCK→BG-LPM）
  - 既知の制約（iOS BGはBE）

## 受け入れ（TST）
- iOS-Android 間で “同一 Service UUID をスキャン/広告している” ことがコード上で確認できる
- Trial中のみ scan/advertise が動く
- willRestoreState が実装され、復元イベントがログに出る

