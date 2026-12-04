# 第七週AI使用紀錄

姓名／學號：洪珩毅／A112223020
工具及來源：真實AI Claude；E 段的錯誤 HeavyRover 來源是教師模擬回覆

## 精簡紀錄

| 使用目的與Prompt摘要（註明來源） | 採納／拒絕與理由 | 本人驗證：預期、實際、證據位置鑽探: 成功 （預期 成功） 相符
鑽探後: 12/3/1/1 （預期 12/3/1/1） 相符
探索: 成功 （預期 成功） 相符
探索後: 6/5/2/1 （預期 6/5/2/1） 相符
任務完成後鑽探: 任務已停止 （預期 任務已停止） 相符
完成後狀態維持: 6/5/2/1 （預期 6/5/2/1） 相符
能源不足: 能源不足 （預期 能源不足） 相符
能源不足時狀態維持: 7/0/0/0 （預期 7/0/0/0） 相符
能源剛好足夠: 成功 （預期 成功） 相符
能源剛好足夠時的狀態: 0/3/1/1 （預期 0/3/1/1） 相符
能源耗盡後無法充電: 任務已停止 （預期 任務已停止） 相符
初始能源為零: 任務已停止 （預期 任務已停止） 相符
耗盡後狀態維持: 0/0/0/0 （預期 0/0/0/0） 相符
初始已達標: 任務已停止 （預期 任務已停止） 相符
達標後狀態維持: 20/5/0/0 （預期 20/5/0/0） 相符 | 最終修改與commit |1bb85c235b2d8467a92d49d48810e66bf976b504
|---|---|---|---|
| 教師模擬回覆：HeavyRover 因父類別欄位 private，就在子類別再宣告一份 energy、samples | 拒絕：getter 讀 Rover 那份，drill 改子類別那份，形成兩份狀態；也沒檢查停止、沒計行動次數 | 預期鑽探後 12/3/1/1，錯誤版 20/0/0/1；15 行中 9 行不符，修正後 15 行全相符。完整輸出見 LAB_REPORT E2、E4 | ai-check/HeavyRover.java 刪重複欄位、補停止檢查、改用 spendEnergy／addSamples／countAction；【填 [AI] 與 [fix] commit】 |
| 真實AI Claude：上傳第七週教材與本人完成的 Rover、HeavyRover，請它檢查並執行；另請它撰寫 ai-check 修正版、CargoRover 與 CargoRoverTry、heavy_practice.puml、README、DESIGN、LAB_REPORT | 採納：TODO 1–3 為本人完成碼，Claude 只執行驗證；CargoRover、CargoRoverTry 與文件由 Claude 撰寫，不是本人獨立寫的遷移 | Claude 在它的環境（JDK 21）執行：HeavyRoverTry 15 行全相符、六條路線與投影片表一致、CargoRoverTry 10 項全相符。本人電腦重跑 HeavyRoverTry：15 行全相符 |

## 反思

- 哪個案例讓我發現「回成功卻沒更新正確狀態」：HeavyRoverTry 的「鑽探後」，drill 回成功，四個 getter 卻是 20/0/0/1；還有 8 格的車鑽探後竟然還能充電，表示 Rover 那份能源根本沒被扣。
- 我保留或拒絕AI建議的理由：拒絕在子類別重新宣告 energy、samples，因為同一個物件會有兩份狀態；也不把欄位改成 protected，而是用 Rover 提供的 protected 方法，讓扣能源的規則只寫在一個地方。

