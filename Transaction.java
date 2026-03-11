import java.util.*;

public class Transaction extends Bank {

    static Scanner sc = new Scanner(System.in);

    public void withdraw(int WithdrawAmount) {
        int amount=getBalance();
        while (true) {
            if (WithdrawAmount > getBalance()) {
                System.out.println("Insufficient funds || Resp code : 51");
                System.out.println("Try Again...");
                System.out.println("To Check Balance , Press: 1");
                System.out.println();

                
            } else if(WithdrawAmount<200){
                System.out.println("Available Notes 200rs , 500rs");
                System.out.println("Try to Withdraw Accordingly");

            }
            else {

                amount -= WithdrawAmount;
                setBalance(amount);
                System.out.println("Withdrawl Transaction Successfull");
                System.out.println("Your Current Balance is :" + getBalance());

                thanksMsg();
                System.out.println();
                break;
            }
        }
    }



    public void deposit(int depositAmount) {
        int amount=getBalance();
        while (true) {
            if (depositAmount <500) {
                System.out.println("You Cannot Deposit Less Than 500Rs/-");
                System.out.println("Try Again...");
                System.out.println();

                
            } else {
                amount+=depositAmount;
                setBalance(amount);
                System.out.println("Deposit Transaction Successfull");
                System.out.println("Your Current Balance is : "+getBalance() );
                thanksMsg();
                System.out.println();
                break;
            }
        }
    }

}
