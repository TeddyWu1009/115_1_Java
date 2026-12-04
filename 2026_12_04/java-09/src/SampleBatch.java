// 類別：SampleBatch（兩批樣本，課後作業）
// 意義：地面站收到的兩批樣本；它不是探測車，也不是樣本盒。
// 作用：實作既有的 SampleSource 介面，回傳兩批合計，所以能直接交給 SampleReport.print。
// 使用約定：每批是 0 至 100 的整數；建構後不再改變，讀取幾次都得到同一個數字。
public class SampleBatch implements SampleSource {
    // firstCount：第一批的樣本數。
    private final int firstCount;
    // secondCount：第二批的樣本數。
    private final int secondCount;

    // 建構子：收到兩批數量並保存。
    public SampleBatch(int firstCount, int secondCount) {
        this.firstCount = firstCount;
        this.secondCount = secondCount;
    }

    // getSamples：實作介面方法，回傳兩批合計；只讀取，不改變狀態。
    @Override
    public int getSamples() {
        return firstCount + secondCount;
    }
}
