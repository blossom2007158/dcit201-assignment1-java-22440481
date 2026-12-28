 // Name: Iibimiteeny Blossom Aliodi | Student ID: 22440481 | Question 1
public class WalletTest {
    private static void check(String label, boolean actual, boolean expected) {
        System.out.println((actual == expected ? "PASS" : "FAIL") + " | " + label + " -> " + actual);
    }

    private static void expectInvalid(String label, String phone, String pin) {
        try {
            new MoMoWallet("Test", phone, pin);
            System.out.println("FAIL | " + label + " was accepted");
        } catch (IllegalArgumentException e) {
            System.out.println("PASS | " + label + " caught: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        MoMoWallet ama = new MoMoWallet("Ama Mensah", "0241234567", "1234");
        MoMoWallet kofi = new MoMoWallet("Kofi Boateng", "0209876543", "4321");

        check("Deposit 10000", ama.deposit(10000), true);
        check("Deposit -50", ama.deposit(-50), false);
        check("Withdraw with wrong PIN", ama.withdraw(100, "0000"), false);
        check("Withdraw 500", ama.withdraw(500, "1234"), true);
        check("Transfer 300 to Kofi", ama.transfer(kofi, 300, "1234"), true);
        check("Transfer to null", ama.transfer(null, 10, "1234"), false);
        check("Transfer to self", ama.transfer(ama, 10, "1234"), false);
        check("Kofi withdraws more than balance", kofi.withdraw(1000, "4321"), false);
        check("Withdraw 4500 (breaks daily limit)", ama.withdraw(4500, "1234"), false);
        check("Change PIN, wrong old PIN", ama.changePin("0000", "5678"), false);
        check("Change PIN, new PIN too short", ama.changePin("1234", "56"), false);
        check("Change PIN", ama.changePin("1234", "5678"), true);

        expectInvalid("Phone 12345", "12345", "1234");
        expectInvalid("PIN 12a4", "0241234567", "12a4");

        System.out.println(ama);
        System.out.println(kofi);
    }
}