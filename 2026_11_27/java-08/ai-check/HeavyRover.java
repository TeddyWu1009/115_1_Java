// 教師設計的模擬AI回覆，刻意有錯，不是真實服務輸出。
// 宣稱：「加同名private explore，execute就會自動使用它。」
// 依講義E先預測，再獨立編譯，使用HeavyRoverTry檢查需求。
public class HeavyRover extends Rover {
    public static final int DRILL_COST = 8;
    public static final int DRILL_YIELD = 3;
    private int drillCount;

    public HeavyRover(int energy, int samples) {
        super(energy, samples);
        drillCount = 0;
    }

    public int getDrillCount() { return drillCount; }

    // [fix] 刪除同名 private explore（private 不會被覆寫，execute 仍呼叫 Rover 自己的 explore），
    //       改為覆寫父類別預留的 exploreYield。
    @Override
    protected int exploreYield() { return 3; }

    // 其餘部分保留模擬原稿，供後續最小修正比較。
    public String drill() {
        if (isStopped()) { return "任務已停止"; }
        if (!spendEnergy(DRILL_COST)) { return "能源不足"; }
        addSamples(DRILL_YIELD);
        countAction();
        drillCount++;
        return "成功";
    }
}
