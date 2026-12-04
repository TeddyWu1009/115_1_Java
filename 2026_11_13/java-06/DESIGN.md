# DESIGN｜第 6 週設計說明

## 1. 練習圖（B2–B3）

![practice](diagrams/practice.svg)

依 MissionStep.java 補入 `+ getEnergy() : int` 與 `+ isSuccessful() : boolean`；兩者都是 public、無參數。保留原欄位與建構子，note 標明省略 getCommand、getResult。

## 2. 四類別責任表（D1）

| 類別 | 保存什麼 | 負責什麼 | 不負責什麼 |
|---|---|---|---|
| MissionStep | command、energy、result | 一步行動後的只讀資料、isSuccessful | 推進任務、輸出 |
| Rover | energy、samples、actionCount | 探索／掃描／充電規則；成功（樣本≥5）或耗盡（能源 0）後 execute 回「任務已停止」且不改狀態 | 讀腳本、記日誌、判斷是否已返回、輸出 |
| Mission | rover、history、returned | 依序讀腳本交給 Rover、每步存成 MissionStep、停止後不再讀不再記、收到 0 先記再停、計算結果與統計 | 行動規則細節、文字輸出格式 |
| MissionLog | 無物件欄位 | 預設腳本、建立 Rover 與 Mission、格式化輸出回放與摘要 | 目前狀態、行動規則、任務流程 |

輸出格式若換成另一種介面，只需改 MissionLog；Rover、Mission、MissionStep 都可以不動。

## 3. 任務關係圖（D3）

![task](diagrams/task_template.svg)

| 從 → 到 | 線 | 多重性 | 程式證據 |
|---|---|---|---|
| Mission → Rover | 關聯（實線） | 1 | 欄位 `private Rover rover;`，建構子傳入 |
| Mission → MissionStep | 關聯（實線） | 0..* | 欄位 `private ArrayList<MissionStep> history;` |
| MissionLog → Rover | 相依（虛線） | — | runMission 的區域變數 `Rover rover = new Rover(...)` |
| MissionLog → Mission | 相依（虛線） | — | runMission 的區域變數 `Mission mission = new Mission(rover)` |
| MissionLog → MissionStep | 相依（虛線） | — | printReplay 的區域變數 `MissionStep step = mission.getStep(i)` |

0..* 是所有合法任務允許的筆數（空腳本或一開始就停止為 0 筆），不是預設腳本剛好的 3 筆。

## 4. SampleCase 初版（E1）

![samplecase](diagrams/samplecase_initial.svg)

初版由 Claude 撰寫（見 AI_USAGE.md），原始碼在 `diagrams/samplecase_initial.puml`。

| 需求 | 設計 |
|---|---|
| 容量在建構時決定並修正到 1..8，新盒為空 | 建構子 `SampleCase(capacity : int)`：小於 1 改 1、大於 8 改 8；`count` 從 0 開始 |
| 只接受正數且放得下的整批；拒絕不改存量；呼叫端要知道成敗 | `store(amount : int) : boolean`：`amount <= 0` 或 `amount > getFreeSpace()` 回傳 false 且 `count` 不變 |
| 能查容量、存量與剩餘空間 | `getCapacity()`、`getCount()`、`getFreeSpace()`；剩餘空間用 `capacity - count` 算出，不另存欄位，避免兩個數字對不上 |
| 一次卸空並回傳份數，空盒回傳 0 | `unload() : int`：回傳目前 `count` 並歸 0 |
| 外部不能任意改寫存量 | `capacity`、`count` 都是 private，不提供 setter |

- commit：921034c5a006a247f171bd657ce58bb2302551cf
- 預測「容量 3，存 2 後再存 2」（紙上推論，未實測）：第一次存 2 成功，存量 2、剩餘空間 1；第二次要存 2 但只剩 1，整批拒絕，回傳 false，存量仍是 2。

## 5. 判讀模擬 AI 類別圖（E2）

模擬 AI 圖的內容依投影片 E2 頁整理。

| 問題（圖上哪裡） | 違反哪句需求 | 哪個呼叫／情境看得出來 |
|---|---|---|
| `store(...) : void` | 「呼叫端要知道成敗」 | `boolean ok = box.store(2);` 無法編譯，被拒絕時呼叫端不知道 |
| `capacity`、`count` 是 public 欄位 | 「外部不能任意改寫存量」 | `box.count = -1;` 直接成立，存量變成不合理的數字 |
| note 寫「直接累加、不檢查」 | 「只接受正數且放得下的整批樣本；拒絕不改存量」 | 容量 3，先存 2 再存 2，存量變成 4，超過容量 |
| 沒有卸空的方法 | 「一次卸空並回傳份數，空盒卸空回傳 0」 | 想把樣本全部取出時沒有方法可呼叫，也拿不到份數 |
| 沒有查容量、剩餘空間的方法 | 「能查容量、存量與剩餘空間」 | 呼叫端想先確認放不放得下，只能直接讀 public 欄位 |
| 建構子沒有說明容量修正 | 「容量在建構時決定並修正到 1..8」 | `new SampleCase(20)` 會得到容量 20 的盒子，超出 1..8 |

採納／拒絕：以上都拒絕，維持初版設計；初版已有 private 欄位、boolean `store`、`unload` 與三個查詢方法，圖不需修改。


## 6. 設計 Prompt（E4）

```text
請依下列需求與我的初版，輸出 PlantUML 類別圖，再列出設計理由與不確定處。
需求：容量在建構時決定並修正到 1..8，新盒為空；只接受正數且放得下的整批樣本，拒絕時不改存量，呼叫端要知道成敗；能查容量、存量與剩餘空間；一次卸空並回傳份數，空盒卸空回傳 0；外部不能任意改寫存量。
設計：欄位 capacity、count 皆為 private int；方法 store(amount : int) : boolean（拒絕時存量不變）、unload() : int、getCapacity() : int、getCount() : int、getFreeSpace() : int；不新增任意 setter。
限制：不用繼承、介面、例外處理、record 或 Lambda。
請提出測試預期：容量 3 先存 2 再存 2、剛好填滿、非正數、卸空、空盒。
不能聲稱我已實測。我的初版：
@startuml
!pragma layout smetana
skinparam classAttributeIconSize 0
hide circle

class SampleCase {
  - capacity : int
  - count : int
  + SampleCase(capacity : int)
  + getCapacity() : int
  + getCount() : int
  + getFreeSpace() : int
  + store(amount : int) : boolean
  + unload() : int
}

note right of SampleCase
  建構：capacity 小於 1 改 1、大於 8 改 8；count 從 0 開始。
  getFreeSpace = capacity - count，用算的，不另存欄位。
  store：amount <= 0 或 amount > getFreeSpace() 時回傳 false，count 不變；
         否則 count += amount，回傳 true。
  unload：回傳目前 count 並歸 0；空盒回傳 0。
  沒有 setter，外部只能透過 store、unload 改存量。
end note
@enduml
```

