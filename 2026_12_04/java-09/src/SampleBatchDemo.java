// 類別：SampleBatchDemo（課後作業入口）
// 作用：用既有的 SampleReport.print 顯示兩批樣本的合計；不新增、不修改報表方法。
public class SampleBatchDemo {
    // main：程式進入點。
    public static void main(String[] args) {
        // 案例 1：兩批 3 份與 8 份，預期合計 11。
        // 漏算第一批會印 8，漏算第二批會印 3，所以 11 能分辨兩種漏算。
        SampleBatch mixed = new SampleBatch(3, 8);
        SampleReport.print("兩批樣本", mixed);
        // 案例 2：兩批皆 0（邊界），預期 0。
        SampleBatch none = new SampleBatch(0, 0);
        SampleReport.print("兩批皆空", none);
        // 案例 3：同一物件再讀一次（一致性），預期仍是 11。
        SampleReport.print("再次讀取", mixed);
    }
}
