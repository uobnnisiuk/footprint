# TASK-0315-agent2-spike-0003-runbook-analysis-align

## 目的（SR）
SPIKE-0003 の runbook と summarize.py を「クロス比較しやすい」形に最小調整する。
（SSOTや大きい仕様追加はしない。計測の整合だけ。）

## 根拠（レビュー）
- [Blocker] proximity_tag 命名不一致（iOS: room/floor/building, Android: near/mid/far）
- [Medium] app_state の表記差（iOS: background, Android: service）がグルーピングに影響
- [Gap] TASK-0310/0311 の out.md が未生成
（docs/reviewes/REVIEW-SPIKE-0003.md）

## 変更範囲（Diff最小）
- `spikes/spike-0003/runbook.md`
- `spikes/spike-0003/analysis/summarize.py`
- `artifacts/runs/SPIKE-0003-sustained-proximity.out.md`
- `artifacts/runs/TASK-0310-*.out.md` と `TASK-0311-*.out.md` を生成（不足分の穴埋め）

## 必須修正
1) runbook の proximity_tag を両OSで `room/floor/building` に統一
- Android 側のタグ指示（near/mid/far）を廃止し、room/floor/building に統一

2) summarize.py で app_state を正規化
- "service" は "background" 相当として扱えるよう正規化（最小マッピングでよい）
- 既存の生値は残しても良いが、グルーピングキーは正規化値を使う

3) out.md の不足を補う
- `artifacts/runs/TASK-0310-agent2-spike-0003-ios.out.md`
- `artifacts/runs/TASK-0311-agent3-spike-0003-android.out.md`
を新規作成し、ビルド手順/注意点/ログ回収手順を簡潔に記載する

## 出力（必須）
- `artifacts/runs/TASK-0315-agent2-spike-0003-runbook-analysis-align.out.md`
  - 変更点要約（runbookタグ統一、app_state正規化、out.md追加）

## 受け入れ（TST）
- runbook の条件タグが iOS/Android で一致している
- summarize.py が iOS/Android を同じ条件グループで比較できる
- 0310/0311 の out.md が artifacts/runs に存在する

