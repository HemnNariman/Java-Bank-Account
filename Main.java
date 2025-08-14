public class Main {
  public static void main(String[] args) {
    BankAccount account = new BankAccount();

    account.setAccountNumber("1234567890");

    System.out.println("Account Number: " + account.getAccountNumber());

    account.setAccountBalance(10000.0);

    System.out.println("Initial Balance $: " + account.getAccountBalance());

    account.setAccountName("Dio Brando");

    System.out.println("Account Name: " + account.getAccountName());

    account.setAccountEmail("DioBrando@jojo.com");

    System.out.println("Account Email: " + account.getAccountEmail());

    account.setAccountPhoneNumber("123-456-7890");

    System.out.println("Account Phone Number: " + account.getAccountPhoneNumber());

    account.deposit(1000.0);
    account.withdraw(500.0);
    account.withdraw(20000.0); // Attempt to withdraw more than balance
    account.deposit(-100.0); // Attempt to deposit a negative amount

    System.out.println("Final Balance $: " + account.getAccountBalance());

  }
}
