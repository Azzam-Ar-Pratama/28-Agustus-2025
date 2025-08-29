public class AccountTest {
    public static void main(String[] args) {
        
        SavingsAccount sa0001 = new SavingsAccount();
        sa0001.balance = 1000;
        sa0001.name = "Azzam";
        sa0001.interestRate = 0.02;
        sa0001.deposit(1000);
        sa0001.balance += sa0001.calcInterest();

        SavingsAccount sa0002 = new SavingsAccount();
        sa0002.balance = 2000;
        sa0002.name = "Radit";
        sa0002.interestRate = 0.02;
        sa0002.balance = 1000;
        sa0002.balance += 0.83;
    }
    
}
