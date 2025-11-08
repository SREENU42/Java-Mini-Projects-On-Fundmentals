// ✅ 2️⃣ Bank Account System
// Task: Simulate simple banking operations.
// Requirements:
// Private fields: accountNumber (long), holderName (String), balance (double)
// Methods:
// deposit(double amount)
// withdraw(double amount) (only if balance is enough)
// checkBalance()
// ➡️ Use operators (+, -) and conditional statements.

class Account{
    private long accountNumber;
    private String accountHolder;
    private double balance;
    
    
    Account(long accountNumber,String accountHolder,double balance){
        this.accountNumber=accountNumber;
        this.accountHolder=accountHolder;
        this.balance=balance;
    }
    
    public double deposit(double amount){
         if(amount>0){
            balance+=amount;
            System.out.println("Deposited Amount:"+amount);
        }else{
            System.out.println("Amount must be Positive");
        }
        return balance;
    }
        
        public double withdraw(double amount){
        if(amount>0&&amount<=balance){
            balance-=amount;
            System.out.println("Withdraw Amount:"+amount);
        }else{
            System.out.println("Amount must be posive");
        }
        return balance;
    }
    
    public double checkBalance(){
        return balance;
    }
    public void displayAccountDetails(){
        System.out.println("=========Account Details===========");
        System.out.println("Account Number:"+accountNumber);
        System.out.println("Account Holder:"+accountHolder);
        System.out.println("Accout Balance:"+balance);
        System.out.println("=====================================");
    }
}
    

class BankAccountSystem{
    public static void main (String[] args) {
        Account ac=new Account(221133,"Muzaiml",50000.0);
        ac.displayAccountDetails();
        
        ac.withdraw(1000);
        ac.deposit(4000);
        System.out.println("Final Balance:"+ac.checkBalance());
    }
}