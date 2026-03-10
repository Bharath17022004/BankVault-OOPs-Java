import java.util.*;

public class Transaction extends Bank {

    static Scanner sc = new Scanner(System.in);

    public void withdraw(int WithdrawAmount) {
        while (true) {
            if (WithdrawAmount > getBalance(WithdrawAmount)) {
                System.out.println("Insufficient funds || Resp code : 51");
                System.out.println("Try Again...");
                System.out.println("To Check Balance , Press: 1");

                
            } else {
                setBalance -= WithdrawAmount;
                break;
            }
        }
    }

}
