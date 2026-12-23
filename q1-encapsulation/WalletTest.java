// Ernest Frimpong Junior
// 22474231
// Question 1 : Test File

public class WalletTest {
    public static void main(String[] args) {
        MomoWallet kate = new MomoWallet ("Kate Mensah", "0242449517", "7954");
        MomoWallet ernest = new MomoWallet ("Ernest Amanfo", "0509294802", "8873");

        //Deposits
        System.out.println("--- Initial Wallets ---");
        System.out.println(ernest);
        System.out.println(kate);

        //Wrong PIN whle withdrawing
        System.out.println("\n--- Deposits ---");
        System.out.println("Ernest deposits 2000:" + ernest.deposit(2000.0));
        System.out.println("Ernest deposits -1000" + ernest.deposit(-1000.0));

        //Succesful Withdrawal
        System.out.println("\n--- Withdrawals ---");
        System.out.println("Ernest withdraws 500 (wrong PIN): " + ernest.withdraw(500.0, "8874"));
        System.out.println("Ernest withdraws 500 (right PIN): " + ernest.withdraw(500.0, "8873"));

        // Transfer from Ernest to Kate
        System.out.println("\n--- Transfer ---");
        System.out.println("Ernest transfers 400 to Kate:" + ernest.transfer(kate, 400.0, "8873"));

        //Withdrawing more than currnt balance
        System.out.println("\n--- Balance and Daily Limit ---");
        System.out.println("Kate withdraws 6600 (not enough balance): " + kate.withdraw(6600.0, "7954"));

        //Exceede Daily Limit
        kate.deposit(10000.0);
        System.out.println("Kate withdraws 7000 (ovr daily limit): " + kate.withdraw(7000.0, "7954"));

        //Changing PIN
        System.out.println("\n--- Change PIN ---");
        System.out.println("Kate's Changing PIN (wrong old PIN): " + kate.changePin("7955", "1999"));
        System.out.println("Kate's Changing PIN (valid): " + kate.changePin("7954", "1999"));

        //Invalid Phone Number
        System.out.println("\n--- Invalid Phone Test ---");
        try {
            MomoWallet badWallet = new MomoWallet("Fake User", "22111", "1234");
        } catch (IllegalArgumentException e) {
            System.out.println("CAUGHT ERROR :" + e.getMessage());
        }

        //Final Wallets
        System.out.println("\n--- Final Wallets ---");
        System.out.println(ernest);
        System.out.println("Ernest's Transcations: " + ernest.getTransactionCount());
        System.out.println(kate);
        System.out.println("Kate's Transcations: " + ernest.getTransactionCount());
    }
}