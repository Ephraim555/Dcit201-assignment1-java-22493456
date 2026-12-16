// Name: Ephraim Sowah-Ablorh SID: 22493456 QUESTION 1
public class WalletTest {
    public static void main(String[] args) {
        MoMoWallet wallet1 = new MoMoWallet("John Mensah", "0244587641", "5245");
        MoMoWallet wallet2 = new MoMoWallet("Gabriella", "0534764123", "2876");
        System.out.println();
        System.out.println("Deposit Tests");
        wallet1.deposit(8000.0);
        wallet2.deposit(-60.0);
        System.out.println();
        System.out.println("Withdrawal Tests");
        wallet1.withdraw(30.0, "ab34");
        wallet1.withdraw(30, "5245");
        wallet2.withdraw(700, "2876");
        wallet1.withdraw(6000, "5245");
        System.out.println();
        System.out.println("Transfer Test");
        wallet1.transfer(wallet2, 500, "5245");
        System.out.println("Pin Change Test");
        wallet2.changePin("2876", "4098");
        System.out.println();
        System.out.println("Wrong Phone Number Test");
        try{
            MoMoWallet tryWallet = new MoMoWallet("Robert Addo", "23456789", "2356");
        } catch (IllegalArgumentException e){
            System.out.println(e.getMessage());
        }
        System.out.println();
        System.out.println("Wallets");
        System.out.println(wallet1.toString());
        System.out.println(wallet2.toString());
    }
}
