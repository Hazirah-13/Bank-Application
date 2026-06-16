class BankApplication {

    private String customerName;
    private String customerAddress;
    private long phoneNumber;
    private double balance;

    // Parameterized Constructor
    public BankApplication(String customerName, String customerAddress,
                           long phoneNumber, double balance) {

        this.customerName = customerName;
        this.customerAddress = customerAddress;
        this.phoneNumber = phoneNumber;
        this.balance = balance;

        System.out.println("Account Created Successfully!");
    }

    // Deposit Method
    public void deposit(double amount) {

        if (amount <= 0) {
            System.out.println("Invalid deposit amount");
        } else {
            balance += amount;
            System.out.println("Deposit success, available balance: " + balance);
        }
    }

    // Withdraw Method
    public void withdraw(double amount) {

        if (amount <= 0) {
            System.out.println("Invalid withdrawal amount");
        } else if (amount > balance) {
            System.out.println("Insufficient funds");
        } else {
            balance -= amount;
            System.out.println("Withdrawal successful, remaining balance: " + balance);
        }
    }

    // Show Balance Method
    public void showBalance() {
        System.out.println("Your balance is " + balance);
    }
}