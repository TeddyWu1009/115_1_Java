// 類別：CargoRoverTry（CargoRover 的測試入口）
// 作用：依規格逐一執行正常、拒絕、邊界與停止案例，並排印出實際與預期，不同時印「不符」。
public class CargoRoverTry {
    public static void main(String[] args) {
        CargoRover c = new CargoRover(20, 0);
        check("裝 2", c.load(2) + "/" + c.getCargo(), "成功/2");
        check("再裝 2（超過剩餘貨位）", c.load(2) + "/" + c.getCargo(), "已拒絕/2");
        check("裝 1（剛好滿載）", c.load(1) + "/" + c.getCargo(), "成功/3");
        check("裝 0", c.load(0) + "/" + c.getCargo(), "已拒絕/3");
        check("原有狀態不變", c.getEnergy() + "/" + c.getSamples() + "/" + c.getActionCount(), "20/0/0");

        CargoRover neg = new CargoRover(20, 0);
        check("裝 -1（負數）", neg.load(-1) + "/" + neg.getCargo(), "已拒絕/0");
        CargoRover full = new CargoRover(20, 0);
        check("一次裝 3（剛好滿載）", full.load(3) + "/" + full.getCargo(), "成功/3");

        CargoRover empty = new CargoRover(0, 0);
        check("初始能源為零", empty.load(1) + "/" + empty.getCargo(), "任務已停止/0");
        CargoRover done = new CargoRover(20, 5);
        check("初始已達標", done.load(1) + "/" + done.getCargo(), "任務已停止/0");

        CargoRover explorer = new CargoRover(20, 0);
        explorer.load(2);
        check("裝貨後仍能探索", explorer.execute(1) + "/" + explorer.getEnergy() + "/"
                + explorer.getSamples() + "/" + explorer.getActionCount() + "/" + explorer.getCargo(),
                "成功/14/2/1/2");
    }

    static void check(String label, String actual, String expected) {
        String mark = actual.equals(expected) ? "相符" : "不符";
        System.out.println(label + ": " + actual + " （預期 " + expected + "） " + mark);
    }
}
