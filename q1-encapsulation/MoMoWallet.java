// Name: Ephraim Sowah-Ablorh SID: 22493456 QUESTION 1
public class MoMoWallet {
    private String ownerName;
    private final String phoneNumber;
    private String pin;
    private double balance = 0;
    private double withdrawnToday;
    private int transactionCount;
    public static final double DAILY_LIMIT = 5000.0;

    // Checks for Phone Number and Pin

    private String checkPhoneNumber(String phoneNumber) {
        if (phoneNumber == null || phoneNumber.length() != 10) {
            throw new IllegalArgumentException(
                    "Invalid Phone Number entered: Phone number must be exactly ten digits.");
        } else if (phoneNumber.charAt(0) != '0') {
            throw new IllegalArgumentException("Phone Number must start with 0");
        }
        for (char p : phoneNumber.toCharArray()) {
            if (!Character.isDigit(p)) {
                throw new IllegalArgumentException("Phone Number Invalid. " + p + " is not a number");
            }
        }
        return phoneNumber;
    }

    private String checkPin(String pin) {
        if (pin == null || pin.length() != 4) {
            throw new IllegalArgumentException("Invalid Pin Number entered: Pin must be exactly four digits.");
        }
        for (char p : pin.toCharArray()) {
            if (!Character.isDigit(p)) {
                throw new IllegalArgumentException("Pin Invalid. " + p + " is not a number");
            }
        }
        return pin;
    }

    public MoMoWallet(String ownerName, String phoneNumber, String pin) {
        this.ownerName = ownerName;
        this.phoneNumber = checkPhoneNumber(phoneNumber);
        this.pin = checkPin(pin);
        System.out.println("Wallet created for " + this.ownerName + " (" + getMaskedPhone() + ")");
    }

    public boolean deposit(double amount) {
        if (amount <= 0) {
            System.out.println("Deposit failed for " + ownerName + ": amount must be greater than 0 (got "
                    + String.format("%.2f", amount) + ")");
            return false;
        }
        this.balance += amount;
        this.transactionCount += 1;
        System.out.println("Deposited GHS " + String.format("%.2f", amount) + " into " + ownerName
                + "'s wallet. New balance: GHS " + String.format("%.2f", balance));
        return true;
    }

    public boolean withdraw(double amount, String pin) {
        if (!this.pin.equals(pin)) {
            System.out.println("Withdrawal failed for " + ownerName + ": incorrect PIN");
            return false;
        }
        if (amount <= 0 || amount > this.balance) {
            System.out.println("Withdrawal of GHS " + String.format("%.2f", amount) + " failed for " + ownerName
                    + ": amount must be greater than 0 and not more than the balance (GHS "
                    + String.format("%.2f", balance) + ")");
            return false;
        } else if((amount + this.withdrawnToday) > DAILY_LIMIT){
            System.out.println("Withdrawal of GHS " + String.format("%.2f", amount) + " failed for " + ownerName + ": would exceed daily limit (GHS " + DAILY_LIMIT +")");
            return false;
        }
        this.balance -= amount;
        this.transactionCount += 1;
        this.withdrawnToday += amount;
        System.out.println("Withdrew GHS " + String.format("%.2f", amount) + " from " + ownerName
                + "'s wallet. New balance: GHS " + String.format("%.2f", balance));
        return true;
    }

    public boolean transfer(MoMoWallet to, double amount, String pin) {
        if (to == null || this == to) {
            System.out.println("Transfer failed for " + ownerName
                    + ": receiver cannot be empty (null) or the same wallet");
            return false;
        }
        if (!withdraw(amount, pin)) {
            System.out.println("Transfer of GHS " + String.format("%.2f", amount) + " from " + ownerName
                    + " to " + to.getOwnerName() + " failed");
            return false;
        }
        to.deposit(amount);
        System.out.println("Transferred GHS " + String.format("%.2f", amount) + " from " + ownerName
                + " to " + to.getOwnerName());
        return true;
    }

    public boolean changePin(String oldPin, String newPin) {
        if (!this.pin.equals(oldPin)) {
            System.out.println("PIN change failed for " + ownerName + ": old PIN is incorrect");
            return false;
        }
        if (newPin == null || newPin.length() != 4) {
            System.out.println("PIN change failed for " + ownerName + ": new PIN must be exactly 4 digits");
            return false;
        }
        for (char p : newPin.toCharArray()) {
            if (!Character.isDigit(p)) {
                System.out.println("PIN change failed for " + ownerName + ": " + p + " is not a number");
                return false;
            }
        }
        this.pin = newPin;
        System.out.println("PIN changed successfully for " + ownerName);
        return true;
    }

    public String getOwnerName() {
        return this.ownerName;
    }

    public String getPhoneNumber() {
        return this.phoneNumber;
    }

    public double getBalance() {
        return this.balance;
    }

    public int getTransactionCount() {
        return this.transactionCount;
    }
    public String getMaskedPhone(){
        return getPhoneNumber().substring(0,3) + "****"+getPhoneNumber().substring(7, 10);
    }

    @Override
    public String toString() {
        return getOwnerName() + " (" + getMaskedPhone()+ "): " + String.format("GHS %.2f",getBalance());
    }
}