public class BankAccount {
  private String accountNumber;
  private double accountBalance;
  private String accountName;
  private String accountEmail;
  private String accountPhoneNumber;

  public void deposit(double amount) {
    if (amount > 0) {
      accountBalance += amount;
      System.out.println("Deposited: " + amount + ". New balance: " + accountBalance);
    } else {
      System.out.println("Deposit amount must be positive.");
    }
  }

  public void withdraw(double amount) {
    if (amount > 0) {
      if (accountBalance - amount >= 0) {
        accountBalance -= amount;
        System.out.println("Withdrawn: " + amount + ". New balance: " + accountBalance);
      } else {
        System.out.println("Insufficient funds for withdrawal.");
      }
    } else {
      System.out.println("Withdrawal amount must be positive.");
    }
  }

  public String getAccountNumber() {
    return accountNumber;
  }

  public double getAccountBalance() {
    return accountBalance;
  }

  public String getAccountName() {
    return accountName;
  }

  public String getAccountEmail() {
    return accountEmail;
  }

  public String getAccountPhoneNumber() {
    return accountPhoneNumber;
  }

  public void setAccountNumber(String accountNumber) {
    this.accountNumber = accountNumber;
  }

  public void setAccountBalance(double accountBalance) {
    this.accountBalance = accountBalance;
  }

  public void setAccountName(String accountName) {
    this.accountName = accountName;
  }

  public void setAccountEmail(String accountEmail) {
    this.accountEmail = accountEmail;
  }

  public void setAccountPhoneNumber(String accountPhoneNumber) {
    this.accountPhoneNumber = accountPhoneNumber;
  }

}