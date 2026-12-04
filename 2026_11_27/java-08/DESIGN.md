# DESIGN｜第 8 週設計說明

## 1. 覆寫標示圖（F1）

![dispatch_practice](diagrams/dispatch_practice.svg)

原始碼：`diagrams/dispatch_practice.puml`。部分視角：

- Rover 補 `# exploreYield() : int`，保留 `- explore() : String`。
- HeavyRover 補同一個 `# exploreYield() : int` 與 D6 的 `+ execute(command : int) : String`，註記標示兩者都是 `@Override`。
- 繼承箭頭仍指 Rover；Mission 的欄位仍是 Rover，不畫 Mission → HeavyRover，因為 Mission 程式沒有用到 HeavyRover。

## 2. 流程在父類別，產量交給子類別

| 誰 | 做什麼 | 在哪個類別 |
|---|---|---|
| `execute(1)` | 停止檢查、指令分派 | Rover（HeavyRover 的 execute 對非 4 的指令交回 `super.execute`） |
| `explore()` | 扣 6 格、加樣本、計次一次 | Rover（private，不被覆寫） |
| `exploreYield()` | 只回答「一次得幾份」 | 依實際物件：Rover 回 2、HeavyRover 回 3、SurveyRover 回 1 |

扣能源、停止、計次只寫在 Rover 一處；子類別只換產量這一小塊，不會每種車重抄、抄錯。

## 3. 課後遷移：SurveyRover（路線 A）

### 規格

- `SurveyRover extends Rover`；建構子 `SurveyRover(int energy, int samples)`，第一行 `super(energy, samples)`。
- 只覆寫 `exploreYield()` 回傳 1（加 `@Override`）；探索仍耗 6 格，其他規則全部沿用。
- 測試入口用 `Rover` 型態參考接收，交給 `Mission`；不用 `if` 判斷車種。

### 測試（`SurveyRoverTry`）

格式：能源/樣本/行動次數/outcome/已讀步數，或 回傳值/能源/樣本/行動次數。

| 案例 | 預期 | 類型 |
|---|---|---|
| 20/0 跑 {1,1,2} | 6/3/3/任務未完成/3 | 正常 |
| 6/4 跑 {1,3} | 0/5/1/任務成功/1 | 能源邊界＋成功優先 |
| 5/0 `execute(1)` | 能源不足/5/0/0 | 拒絕 |
| 20/5 `execute(1)` | 任務已停止/20/5/0 | 已停止 |
| 本人反例：20/3 跑 {1} | 14/4/1/任務未完成/1 | 抓「忘了覆寫（會變 14/5 任務成功）」與「產量方法多計次（行動次數變 2）」 |
| 比較：一般車 20/0 跑 {1,1,2} | 6/5/3/任務成功/3 | 同腳本一般車 3 步內成功 |

產量較少不代表比較差：精細採樣車三步內無法完成，是規格效果。實際輸出見 LAB_REPORT 課後遷移段，6 項全「相符」。
