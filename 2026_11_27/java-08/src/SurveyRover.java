// 類別：SurveyRover（精細採樣車，課後遷移路線 A）
// 意義：一種探測車（extends Rover），探索同樣耗 6 格能源，但只得 1 份樣本。
// 作用：只覆寫 exploreYield()；扣能源、停止檢查、計次都沿用 Rover 的探索流程，不重寫 execute。
public class SurveyRover extends Rover {
    // 建構子：能源與樣本交給父類別 Rover 保存。
    public SurveyRover(int energy, int samples) {
        super(energy, samples);
    }

    // exploreYield：精細採樣，探索一次只得 1 份。只回傳數字，不改任何狀態。
    @Override
    protected int exploreYield() {
        return 1;
    }
}
