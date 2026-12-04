// 類別：SurveyRoverTry（課後遷移路線 A 的測試入口）
// 作用：精細採樣車用 Rover 型態參考接收、交給 Mission；不用 if 判斷車種。
//       印出 能源/樣本/行動次數/outcome/已讀步數 或 回傳值/能源/樣本/行動次數，和預期比對。
public class SurveyRoverTry {
    public static void main(String[] args) {
        // 規格四案例
        mission("20/0 {1,1,2}", new SurveyRover(20, 0), new int[] {1, 1, 2}, "6/3/3/任務未完成/3");
        mission("6/4 {1,3}", new SurveyRover(6, 4), new int[] {1, 3}, "0/5/1/任務成功/1");
        Rover low = new SurveyRover(5, 0);
        direct("5/0 execute(1)", low, "能源不足/5/0/0");
        Rover done = new SurveyRover(20, 5);
        direct("20/5 execute(1)", done, "任務已停止/20/5/0");

        // 本人反例：20/3 探索一次。正確是 14/4/1（還差 1 份，任務未完成）。
        // 能抓到的錯：忘了覆寫或 @Override 沒生效 → 得 2 份變 14/5 任務成功；
        //            exploreYield 裡多 countAction → 行動次數 2。
        mission("反例 20/3 {1}", new SurveyRover(20, 3), new int[] {1}, "14/4/1/任務未完成/1");

        // 與一般車比較：同樣 20/0 跑 {1,1,2}，一般車 3 步內成功，精細採樣車未完成（規格效果，不是比較差）。
        mission("比較 一般車 20/0 {1,1,2}", new Rover(20, 0), new int[] {1, 1, 2}, "6/5/3/任務成功/3");
    }

    static void mission(String label, Rover rover, int[] script, String expected) {
        Mission m = new Mission(rover);
        m.run(script);
        check(label, rover.getEnergy() + "/" + rover.getSamples() + "/" + rover.getActionCount()
                + "/" + m.getOutcome() + "/" + m.getStepCount(), expected);
    }

    static void direct(String label, Rover rover, String expected) {
        String result = rover.execute(1);
        check(label, result + "/" + rover.getEnergy() + "/" + rover.getSamples() + "/"
                + rover.getActionCount(), expected);
    }

    static void check(String label, String actual, String expected) {
        String mark = actual.equals(expected) ? "相符" : "不符";
        System.out.println(label + ": " + actual + " （預期 " + expected + "） " + mark);
    }
}
