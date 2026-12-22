// Sharon Kwakye
// 22466365
// A campus start-up wants a simple mobile money wallet. The balance and PIN must not be read or changed directly from outside the class. Every change must go through methods that check the rules.
public class WalletTest {
     public static void main(String[] args) {
        MoMoWallet ama = new MoMoWallet("Ama Mensah", "0241234567", "1234");
        MoMoWallet kwame = new MoMoWallet("Kwame Boateng", "0559876543", "4321");

        // 1. Valid and invalid deposits
        System.out.println("Valid deposit (6000): " + ama.deposit(6000.0));
        System.out.println("Invalid deposit (-50): " + ama.deposit(-50.0));
        System.out.println("Invalid deposit (0): " + ama.deposit(0.0));

        // 2. Withdrawal with wrong PIN
        System.out.println("Withdraw with wrong PIN (200): " + ama.withdraw(200.0, "9999"));

        // 3. Successful withdrawal
        System.out.println("Valid withdraw (500): " + ama.withdraw(500.0, "1234"));

        // 4. Transfer between wallets
        System.out.println("Transfer Ama -> Kwame (1000): " + ama.transfer(kwame, 1000.0, "1234"));

        // 5. Withdrawal larger than balance
        System.out.println("Withdraw larger than balance (99999): " + ama.withdraw(99999.0, "1234"));

        // 6. Withdrawal that breaks DAILY_LIMIT (5000.0)
        // Ama has already used 500 + 1000 = 1500 towards DAILY_LIMIT today.
        System.out.println("Withdraw exceeding daily limit (3600): " + ama.withdraw(3600.0, "1234"));

        // 7. PIN change (valid and invalid old PIN checks)
        System.out.println("Change PIN with wrong old PIN: " + ama.changePin("0000", "2468"));
        System.out.println("Change PIN with valid old PIN: " + ama.changePin("1234", "2468"));

        // 8. Invalid phone number caught by constructor
        try {
            new MoMoWallet("Kofi Badu", "241234567", "1111");
            System.out.println("ERROR: Invalid phone number was accepted.");
        } catch (IllegalArgumentException e) {
            System.out.println("Caught invalid phone number: " + e.getMessage());
        }

        // 9. Print both wallets and transaction counts at the end
        System.out.println("--- Final Wallet States ---");
        System.out.println(ama + " | Transactions: " + ama.getTransactionCount());
        System.out.println(kwame + " | Transactions: " + kwame.getTransactionCount());
    }
}
