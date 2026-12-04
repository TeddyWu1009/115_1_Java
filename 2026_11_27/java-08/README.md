# java-08：覆寫與父類別參考

## JDK

Oracle JDK 24.0.1（請在本人電腦用 `java -version`、`javac -version` 確認後更新）

## 入口（src 共 13 檔：examples 三檔＋starter 八檔＋課後遷移兩檔）

| 入口 | 用途 |
|---|---|
| `MemberDemo` | 會員範例：父類別參考呼叫 describe，執行 VIP 覆寫的版本 |
| `MissionLog` | 主任務（預設腳本 {1, 1, 2}），一般車 6/5/3 任務成功 |
| `HeavyRoverTry` | 重型探測車 15 行檢查 |
| `CompareMissions` | 一般車與重型車跑同一份腳本 {1, 1, 2} 的兩段報表 |
| `DrillMissionTry` | 指令 4（鑽探）14 行檢查 |
| `SurveyRoverTry` | 課後遷移路線 A：精細採樣車 |

## 完成度

- TODO 1：`Rover.explore` 改用 `addSamples(exploreYield())`
- TODO 2：`HeavyRover` 覆寫 `protected int exploreYield()` 回傳 3
- TODO 3：`CompareMissions` 兩個 `Rover` 型態參考，各配新車、新 `Mission`
- TODO 4：`HeavyRover` 覆寫 `execute`，指令 4 交給 `drill()`，其他交回 `super.execute`
- HeavyRoverTry 15 行、DrillMissionTry 14 行全「相符」；CompareMissions 兩段完整報表
- `experiments/D5`：兩個邊界案例與本人反例；`experiments/B3`：`super.describe()` 實驗副本
- `ai-check/`：完成的 Rover、HeavyRoverTry、最小修正後的模擬 AI HeavyRover，15 行全「相符」
- 課後遷移：路線 A `SurveyRover`、`SurveyRoverTry`，6 項全「相符」
- `diagrams/dispatch_practice.svg`：目前的 SVG 依 puml 內容以 Graphviz 繪製，成員與註記和 puml 相同；本人電腦取得 PlantUML jar 後應以下方指令重新產圖覆蓋

## 執行方式

在 `java-08` 目錄：

```powershell
javac -encoding UTF-8 -d out src/*.java
java -cp out MemberDemo
java -cp out MissionLog
java -cp out HeavyRoverTry
java -cp out CompareMissions
java -cp out DrillMissionTry
java -cp out SurveyRoverTry
```

`ai-check` 與 `src` 都有 `HeavyRover`，要分開編譯：

```powershell
javac -encoding UTF-8 -d out-ai ai-check/*.java
java -cp out-ai HeavyRoverTry
```

experiments 也分開編譯：

```powershell
javac -encoding UTF-8 -d out-d5 src/Rover.java src/HeavyRover.java src/Mission.java src/MissionStep.java experiments/D5/BoundaryTry.java
java -cp out-d5 BoundaryTry
javac -encoding UTF-8 -d out-b3 experiments/B3/*.java
java -cp out-b3 MemberDemo
```

重新產圖：

```powershell
cmd /c "java -jar C:\ClassTools\plantuml.jar -charset UTF-8 -tsvg -pipe < diagrams\dispatch_practice.puml > diagrams\dispatch_practice.svg"
```
