public class SavingsAccount {
    public double balance;
    public double interestRate = 0.01;
    public String name;
    
    public double calcInterest(){
    double interest = balance * interestRate / 12;
    return interest;
    }
    public void deposit(int x){
    balance += x;
    }

    public void displayCustomer(){
    System.out.println("Customer: "+ name);
    System.out.println("Balance: " + balance);
    System.out.println("Rate: " + interestRate);   
    }

public static void main(String[] args) {
    int balance1 = 1000;
    String name1 = "Azzam";
    
    int balance2 = 2000;
    String name2 = "Radit";
    }
}
