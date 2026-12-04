// 類別：CargoRover（載貨探測車，第 7 週課後獨立遷移）
// 意義：一種探測車（is-a Rover），沿用 Rover 的探索、掃描、充電與全部狀態。
// 作用：新增「裝載貨物」能力。貨物不是科學樣本：裝貨不耗能源、不加樣本、不計行動次數。
public class CargoRover extends Rover {
    // CAPACITY：貨位上限，固定 3。
    public static final int CAPACITY = 3;
    // cargo：目前裝載的貨物數量，初始 0。
    private int cargo;

    // 建構子：能源與樣本交給 Rover 保存，再設定自己的貨物數量。
    public CargoRover(int energy, int samples) {
        super(energy, samples);
        cargo = 0;
    }

    // getCargo：回傳目前貨物數量。
    public int getCargo() { return cargo; }

    // load：裝載 amount 件貨物。
    // 已停止 → 任務已停止；amount <= 0 或超過剩餘貨位 → 已拒絕；其餘 → 成功。
    // 拒絕時 cargo 不變；用 amount > CAPACITY - cargo 判斷，避免先相加再比較。
    public String load(int amount) {
        if (isStopped()) { return "任務已停止"; }
        if (amount <= 0 || amount > CAPACITY - cargo) { return "已拒絕"; }
        cargo += amount;
        return "成功";
    }
}
