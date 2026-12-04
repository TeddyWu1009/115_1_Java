# DESIGN｜第 7 週設計說明

## 1. 繼承圖（D1、D5）

![heavy_practice](diagrams/heavy_practice.svg)

原始碼：`diagrams/heavy_practice.puml`。部分視角，只列本週指定成員：

- Rover：三個 private 欄位、建構子、`execute`、`isStopped`，以及本週新增的三個 `#`（protected）方法。
- HeavyRover：只列新增的成員：兩個 static 常數、`drillCount`、建構子、`getDrillCount`、`drill`；繼承來的方法不重畫。
- 空心三角形指向父類別 Rover。
- Mission 仍只關聯 Rover，不畫 Mission → HeavyRover，因為 Mission 的程式沒有用到 HeavyRover。

## 2. is-a 與 has-a 的理由

| 類別 | 關係 | 理由 |
|---|---|---|
| VipMember 與 Member | is-a（繼承） | VIP 是一種會員，購物得點規則對 VIP 同樣適用 |
| HeavyRover 與 Rover | is-a（繼承） | 重型探測車是一種探測車，探索、掃描、充電與停止規則都沿用，只新增鑽探 |
| Mission 與 Rover | has-a（欄位） | 任務使用一台車，任務本身不是車 |
| Mission 與 MissionStep | has-a（欄位） | 任務保存多筆紀錄 |

如果寫成 `Mission extends Rover`，`mission.execute(1)`、`mission.getEnergy()` 都會變成合法呼叫，但任務不是一台車，這些操作不合理。

## 3. 課後獨立遷移：CargoRover（路線 A）

### 規格

- `CargoRover extends Rover`；建構子 `CargoRover(int energy, int samples)`，第一行 `super(energy, samples)`。
- 自己的狀態：`private int cargo`，初始 0；`getCargo()` 回傳它。
- 容量固定 3（`CAPACITY = 3`）；貨物不是科學樣本。
- `String load(int amount)`：
  - 已停止 → `任務已停止`
  - `amount <= 0` 或超過剩餘貨位 → `已拒絕`，cargo 不變
  - 其餘 → cargo 增加，回傳 `成功`
- 裝貨不耗能源、不加樣本、不加 actionCount。
- 剩餘貨位用 `amount > CAPACITY - cargo` 判斷，避免先相加再比較。

### 測試（`CargoRoverTry`）

| 案例 | 呼叫 | 預期 | 類型 |
|---|---|---|---|
| 1 | (20,0) `load(2)` | 成功/2 | 正常 |
| 2 | 接著 `load(2)` | 已拒絕/2 | 超過剩餘貨位 |
| 3 | 接著 `load(1)` | 成功/3 | 剛好滿載 |
| 4 | 接著 `load(0)` | 已拒絕/3 | 非正數 |
| 5 | 原有三個 getter | 20/0/0 | 裝貨不影響能源、樣本、行動次數 |
| 6 | (20,0) `load(-1)` | 已拒絕/0 | 負數 |
| 7 | (20,0) `load(3)` | 成功/3 | 一次剛好滿載 |
| 8 | (0,0) `load(1)` | 任務已停止/0 | 已耗盡 |
| 9 | (20,5) `load(1)` | 任務已停止/0 | 已達標 |
| 10 | 裝 2 後 `execute(1)` | 成功/14/2/1/2 | 沿用父類別探索，cargo 不受影響 |

實際輸出見 LAB_REPORT 課後遷移段，10 項全部「相符」。
