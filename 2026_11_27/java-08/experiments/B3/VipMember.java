// 類別：VipMember（第 8 週範例：VIP 會員）
// 意義：VIP 是一種會員（extends Member），多了「領取加贈點數」的能力。
// 作用：示範覆寫：用和父類別相同的簽名重新定義 describe()，讓 VIP 有自己的說明文字。
// Member 的 private 狀態仍在同一個物件內，但不是子類別繼承的成員。
public class VipMember extends Member {
    // bonusCount：已領取加贈點數的次數；是 VIP 自己才有的欄位。
    private int bonusCount;

    // 建構子：第一行 super(name) 先執行父類別 Member 的建構子，再設定 VIP 自己的欄位。
    public VipMember(String name) {
        super(name);
        bonusCount = 0;
        System.out.println("VipMember 建構子: " + name);
    }

    // B3 實驗版（experiments 副本，不是正式 src）：
    // 沿用父類別 describe() 的文字，再加上 " / VIP"。super.describe() 不會建立另一個 Member 物件，
    // 讀的是同一個物件裡 Member 宣告的 name、points。
    @Override
    public String describe() {
        return super.describe() + " / VIP";
    }

    // getBonusCount：回傳已領取加贈的次數。
    public int getBonusCount() { return bonusCount; }

    // claimBonus：領取加贈 20 點，並把領取次數加 1；透過父類別的 addPoints 加點數。
    public void claimBonus() {
        addPoints(20);
        bonusCount++;
    }
}
