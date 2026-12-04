# 第 9 週 AI 使用紀錄

學生姓名／學號：洪珩毅／A112223020

| 來源與目的 | 人工草案與 Prompt 摘要 | 回覆摘要與採納理由 | 人工驗證與最小修正 |
|---|---|---|---|
 呼叫者：SampleReport.print 要同時讀重型探測車與樣本盒。必要操作：無參數的 `int getSamples()`。限制：資料由各來源自己保存，讀取不改狀態，報表參數要能收任何來源。驗收：完成任務的重型車印 `重型探測車 樣本數=6`、4 份的盒子印 `樣本盒 樣本數=4`、空盒印 `空盒 樣本數=0` | 回覆的輸出格式與讀取寫法可用；但參數型態寫成 `Rover`，會排除樣本盒，拒絕此參數設計 | 預測車能通過、盒不能。ai-check 副本編譯：`incompatible types: SampleTray cannot be converted to Rover`（兩處）。參數改為 `SampleSource`，恢復三個呼叫，重跑得到 6、4、0 |
| 真實 AI：Claude（Anthropic），2026-12-04 | 上傳第九週投影片與 starter、examples、ai 檔，請 Claude 完成 TODO 1–4、課後作業 SampleBatch／SampleBatchDemo，並撰寫 LAB_REPORT 與本紀錄 | 採納並標明來源：TODO 1–4、SampleBatch、SampleBatchDemo 與兩份文件由 Claude 撰寫，不是本人獨立完成 | Claude 在它的環境（OpenJDK 21）執行：CompareMissions 與第八週基準相同（6/5/3、8/6/2）、HeavyRoverTry 15 行全相符、SampleReportDemo 印 6、4、0、SampleBatchDemo 印 11、0、11；B4 兩個實驗與漏寫 public 的診斷都和投影片一致
