// ✅ 8️⃣ ATM Simulator

// Task: Basic menu-driven operations.

// Requirements:
// Field: balance (double)
// Menu (using switch case):
// 1 → Deposit
// 2 → Withdraw
// 3 → Check balance
// 4 → Exit
// ➡️ Uses operators + switch.


import java.util.Scanner;

public class AtmApp{
  public static void main (String[] args) {
    Scanner sc=new Scanner(System.in);
    
    double balance=0.0;
    
    while(true){
      System.out.println("=======ATM MENU========");
      System.out.println("1.Deposit");
      System.out.println("2.Withdraw");
      System.out.println("3.Check Balance");
      System.out.println("4.Exit");
      System.out.println("Enter Your Choice: ");
      
      int choice=sc.nextInt();
      
      
      switch(choice){
        case 1:
        System.out.println("Enter Your Deposit Amount: ");
        double deposit=sc.nextDouble();
        balance+=deposit;
        System.out.println("Deposited Successfull..");
        break;
        case 2:
        System.out.println("Enter Your withdraw Amount: ");
        double withdraw=sc.nextDouble();
        if(withdraw<=balance){
          balance-=withdraw;
          System.out.println("Withdraw Successful..");
        }else{
          System.out.println("Insufficient Balance....");
        }
        break;
        case 3:
        System.out.println("Current Balance:"+balance);
        break;
        case 4:
        System.out.println("Thanks for using ATM ,Bye ");
        System.exit(0);
        default:
        System.out.println("Invalid Try Again");
          
      }
      
      
      
    }
  }
}