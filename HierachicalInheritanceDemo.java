class Account
{
   double balance;
   void showBalance()
   {
      System.out.println("Balance: "+balance);
   }
}

class SavingsAccount extends Account{
   double interestRate;
}

class CurrentAccount extends Account{
    double overdraftLimit;
}

public class HierachicalInheritanceDemo
{
   public static void main(String[] args)
   {
     SavingsAccount sa=new SavingsAccount();
     sa.balance=50000;
     sa.interestRate=4.5;
     sa.showBalance();
   }
}