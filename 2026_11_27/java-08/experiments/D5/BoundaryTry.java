// 類別：BoundaryTry（D5 本人測試入口，放在 experiments）
// 作用：用完成的 Rover、HeavyRover、Mission 測兩個邊界案例與一個本人反例。
//       每個案例都用新車、新任務；兩種車都用 Rover 型態參考交給 Mission。
// 編譯（在 java-08 目錄）：
//   javac -encoding UTF-8 -d out-d5 src/Rover.java src/HeavyRover.java src/Mission.java src/MissionStep.java experiments/D5/BoundaryTry.java
//   java -cp out-d5 BoundaryTry
public class BoundaryTry {
    public static void main(String[] args) {
        // 邊界 1：6 格、2 份，腳本 {1, 3}
        run("邊界1 一般車 6/2 {1,3}", new Rover(6, 2), new int[] {1, 3}, "0/4/1/能源耗盡/1");
        run("邊界1 重型車 6/2 {1,3}", new HeavyRover(6, 2), new int[] {1, 3}, "0/5/1/任務成功/1");
        // 邊界 2：5 格、0 份，腳本 {1}（能源差一格不夠探索）
        run("邊界2 一般車 5/0 {1}", new Rover(5, 0), new int[] {1}, "5/0/0/任務未完成/1");
        run("邊界2 重型車 5/0 {1}", new HeavyRover(5, 0), new int[] {1}, "5/0/0/任務未完成/1");
        // 本人反例：重型車 6 格、1 份探索一次。
        // 能抓到的錯：exploreYield() 裡多寫 countAction()（行動次數會變 2）、
        // 或 TODO 1 漏做／產量沒覆寫（樣本會是 3 而不是 4）。
        run("反例 重型車 6/1 {1}", new HeavyRover(6, 1), new int[] {1}, "0/4/1/能源耗盡/1");
        // 本人反例 2：初始已達標的重型車，腳本 {1} → 不讀不記、狀態不變。
        // 能抓到的錯：停止後仍讀下一個指令（步數會是 1）。
        run("反例 重型車 20/5 {1}", new HeavyRover(20, 5), new int[] {1}, "20/5/0/任務成功/0");
    }

    // run：建立新任務執行腳本，印出 能源/樣本/行動次數/outcome/已讀步數，和預期比對。
    static void run(String label, Rover rover, int[] script, String expected) {
        Mission mission = new Mission(rover);
        mission.run(script);
        String actual = rover.getEnergy() + "/" + rover.getSamples() + "/"
                + rover.getActionCount() + "/" + mission.getOutcome() + "/"
                + mission.getStepCount();
        String mark = actual.equals(expected) ? "相符" : "不符";
        System.out.println(label + ": " + actual + " （預期 " + expected + "） " + mark);
    }
}
