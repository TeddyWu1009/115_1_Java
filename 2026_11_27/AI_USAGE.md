# 第八週AI使用與驗證紀錄

學生姓名／學號：洪珩毅／A112223020

| 使用目的與來源 | Prompt／建議摘要 | 採納或拒絕及理由 | 人工驗證方式與結果 | 最終修改 |
|---|---|---|---|---|
 | 讓重型車探索得 3 份；建議在子類別新增同名 private explore，宣稱 execute 會自動使用它 | 拒絕：父類別 private 方法不被繼承、不能覆寫，Rover.execute 仍走 Rover 自己的 explore，產量還是 2 | 先預測可編譯但產量不變；HeavyRoverTry「探索後」「完成後狀態維持」6/5/2/1（預期 6/6/2/1）不符；在 AI 的 explore 前加 @Override 編譯失敗；修正後同一入口 15 行全相符（LAB_REPORT E2–E4） | ai-check/HeavyRover.java 刪除 private explore，改為 @Override protected int exploreYield() 回傳 3；drill 不變 |
本人E1預測：能編譯，但 execute(1) 仍走 Rover 的 private explore，重型車探索只得 2 份，「探索後」會是 6/5/2/1。
三至五句補強Prompt：請在 HeavyRover extends Rover 中只新增 @Override protected int exploreYield()，無參數，固定回傳 3。這個方法只回傳數字，不可扣能源、加樣本或呼叫 countAction()，也不要新增 private explore 或改 Rover 的 execute。Rover 的 private explore() 會呼叫 exploreYield()，所以覆寫它就能改變產量。預期 new HeavyRover(20, 0) 跑 {1, 1, 2} 最終 8/6/2 任務成功、只讀 2 步；new HeavyRover(6, 2) 跑 {1, 3} 最終 0/5/1 任務成功、只讀 1 步。
