# java-07：繼承與新增能力

## JDK

Oracle JDK 24.0.1

## 入口

| 入口 | 用途 |
|---|---|
| `MemberDemo` | 會員範例：建構順序與繼承的方法 |
| `MissionLog` | 主任務（預設腳本 {1, 1, 2}） |
| `HeavyRoverTry` | 重型探測車十五行檢查 |
| `CargoRoverTry` | 課後獨立遷移：載貨探測車測試 |

## 完成度

- TODO 1：`Rover.spendEnergy` 完成，`explore`、`scan` 改用 `spendEnergy`、`addSamples`、`countAction`
- TODO 2：`HeavyRover` 新增 `drillCount`，建構子設 0，`getDrillCount` 回傳它
- TODO 3：`HeavyRover.drill` 先檢查停止，再用 `spendEnergy`，成功才加樣本、計次與鑽探次數
- HeavyRoverTry 十五行全「相符」；六條舊路線輸出不變
- E 段：`ai-check/` 放完成的 Rover、修正後的 AI HeavyRover、HeavyRoverTry
- 課後獨立遷移：路線 A `CargoRover` 與 `CargoRoverTry`
- `diagrams/heavy_practice.svg`：待取得 PlantUML jar 後產生

## 執行方式

在 `java-07` 目錄：

```powershell
javac -encoding UTF-8 -d out src/*.java
java -cp out MemberDemo
java -cp out MissionLog
java -cp out HeavyRoverTry
java -cp out CargoRoverTry
```

`ai-check` 與 `src` 都有 `HeavyRover`，要分開編譯：

```powershell
javac -encoding UTF-8 -d out-ai ai-check/*.java
java -cp out-ai HeavyRoverTry
```
