// Ernest Frimpong Junior
// 22474231
// Question 1: Encapsulation

public class MomoWallet {
    public static final double DAILY_LIMIT = 5000.0;
    private String ownerName;
    private final String phoneNumber;
    private String pin;
    private double balance;
    private double withdrawnToday;
    private int transactionCount;

    public MomoWallet(String ownerName, String phoneNumber, String pin) {
        if (phoneNumber == null || phoneNumber.length() != 10 || !phoneNumber.startsWith("0")) {
            throw new IllegalArgumentException("Phone Number must be 10 digits starting with o.");
        }
        for (int i = 0; i < phoneNumber.length(); i++) {
            if (!Character.isDigit(phoneNumber.charAt(i))) {
                throw new IllegalArgumentException("Phone Number must contain only digits. ");
            }
        }

        if (pin == null || pin.length() != 4) {
            throw new IllegalArgumentException("Pin must be exactly 4 digits. ");
        }
        for (int i = 0; i < pin.length(); i++) {
            if (!Character.isDigit(pin.charAt(i))) {
                throw new IllegalArgumentException("Pin must contain only digits. ");
            }
        }

        this.ownerName = ownerName;
        this.phoneNumber = phoneNumber;
        this.pin = pin;
        this.balance = 0.0;
        this.withdrawnToday = 0.0;
        this.transactionCount = 0;
    }

    public boolean deposit (double amount ) {
        if (amount <= 0) {
            return false;
        }
        this.balance = this.balance + amount;
        this.transactionCount++;
        return true;
    }

   public boolean withdraw (double amount, String pin) {
        if (pin == null || !this.pin.equals(pin)) {
            return false;
        }
        if (amount <= 0) {
            return false;
        }
        if (amount > this.balance || this.withdrawnToday + amount > DAILY_LIMIT) {
            return false;
        }
        this.balance = this.balance - amount;
        this.withdrawnToday = this.balance + amount;
        this.transactionCount++;
        return true;
    }

    public boolean transfer (MomoWallet to, double amount, String pin) {
        if ( to == null || to == this) {
            return false;
        }
        if (this.withdraw(amount, pin)){
            to.deposit(amount);
            return true;
        }
        return false;
    }

    public boolean changePin ( String oldPin,String newPin) {
        if (oldPin == null || !this.pin.equals(oldPin)) {
            return false;
        }
        if (newPin == null || newPin.length() != 4) {
            return false;
        }
        for (int i = 0; i < newPin.length(); i++) {
            if (!Character.isDigit(newPin.charAt(i))) {
                return false;
            }
        }
        this.pin = newPin;
        return true;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public double getBalance() {
        return balance;
    }

    public int getTransactionCount() {
        return transactionCount;
    }

    public String getMaskedPhone() {
        return phoneNumber.substring(0, 3) + "****" + phoneNumber.substring(7);
    }

    @Override
    public String toString()  {
        return ownerName + " (" + getMaskedPhone() + "): GHS " + balance;
    }
}


