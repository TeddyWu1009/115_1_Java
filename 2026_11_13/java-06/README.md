# java-06：用類別圖分配責任

## 四類別責任

| 類別 | 保存什麼 | 負責什麼 |
|---|---|---|
| `Rover` | energy、samples、actionCount | 目前狀態與行動規則；成功或耗盡後 `execute` 回「任務已停止」且不改狀態 |
| `Mission` | rover、history、returned | 依序執行腳本、停止後不讀不記、指令 0 先記錄再停、計算結果與統計 |
| `MissionStep` | command、energy、result | 一步行動後的只讀快照 |
| `MissionLog` | 無物件欄位 | 固定腳本入口、建立 `Rover` 與 `Mission`、印出報表 |

## 入口

| 入口 | 用途 |
|---|---|
| `MissionLog` | 完整任務（預設腳本 {1, 1, 2}） |
| `RoverDemo` | 只示範 `Rover` |

## JDK

Oracle JDK 24.0.1

## 編譯執行

在 `java-06` 目錄：

```powershell
javac -encoding UTF-8 -d out src/*.java
java -cp out MissionLog
java -cp out RoverDemo
```
