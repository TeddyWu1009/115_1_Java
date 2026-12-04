# 第六週AI使用紀錄

| 欄位 | 本人紀錄 |
|---|---|
| 使用工具／方式 | 真實AI：Claude。java-06/src 的 Mission TODO 1–3 由AI產生程式碼，本人閱讀後保留；SampleCase 初版（samplecase_initial.puml）、E2 問題表、E4 Prompt，以及 README、DESIGN、LAB_REPORT、practice、task_template 也由AI撰寫。SampleCase 初版不是本人先畫的人工初版。E2 判讀的對象是教師模擬AI圖，不是真實AI回覆 |
| 目的與提問摘要 | 請AI說明第六週要做什麼、Mission.run 每一輪的順序（先檢查 isStopped、再 execute、再用執行後能源建立 MissionStep、指令 0 先記錄再停），以及為什麼 Rover 已經會回「任務已停止」，Mission 還要自己檢查停止；並請AI依投影片的樣本盒需求寫出 SampleCase 類別圖 |
| 建議與本人處理 | AI 說明 Rover 管「停止後不再改狀態」，Mission 管「停止後不再讀、不再記」；反例為拿掉 run 的停止檢查後跑 {1,1,1,1}，日誌多一筆「任務已停止」、拒絕=1、略過=0，而最終狀態仍是任務成功。本人採納，保留 run 開頭的 isStopped 檢查。SampleCase 採用 private 欄位、boolean store、剩餘空間用算的；拒絕模擬AI圖的 void store、public 欄位與直接累加 |

## 我的反思

哪一句需求幫我判斷AI建議：「停止後的指令不讀也不記」，讓我知道 run 一定要先檢查 isStopped，不能只靠 Rover 拒絕。只看類別圖還不能證明什麼：哪一句需求幫我判斷AI建議：「停止後的指令不讀也不記」，讓我知道 run 一定要先檢查 isStopped，不能只靠 Rover 拒絕。只看類別圖還不能證明什麼：圖只看得到欄位、方法名稱和回傳型態，看不出 store 裡面有沒有真的檢查超量；就算 store 回傳 boolean，也可能直接累加，要實際跑超量反例（容量 3 先存 2 再存 2）才能證明會被拒絕、存量不變。
