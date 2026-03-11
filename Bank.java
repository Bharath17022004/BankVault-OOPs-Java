public class Bank {

    private String accountNum;
    private int pin;
    private int balance = 1000;
    String cusName;

    // set method for pin number
    void setPin(int pin) {
        if (pin >= 1000 && pin <= 9999) {
            this.pin = pin;
        } else {
            System.out.println("Invalid Pin  || Try Again Later");
        }
    }

    // get method for pin number
    int getPin() {
        return pin;
    }

    // set method for account number
    void setAccountNO(String AccountNum) {

        if (AccountNum.length() >= 11 || AccountNum.length() >= 16) {
            int firstTwoNum = Integer.parseInt(AccountNum.substring(0, 2));
            if (firstTwoNum >= 9 && firstTwoNum <= 18) {
                this.accountNum = AccountNum;
            } else {
                System.out.println("Invalid AccountNumber || Try Again Later ");
            }
        }
    }

    // get method for account number

    String getAccountNum() {
        return accountNum;
    }

    void setBalance(int amount) {
        if (amount >= 500) {
            balance = +amount;
        }
    }

    // balance get method
    int getBalance() {
        return balance;
    }


    void greetings(String name){
        System.out.println("Hi "+name + " Welcome To Bank" );
    }

     void thanksMsg(){
        System.out.println("Thanks For Visiting..." );
    }

    public static void main(String[] args) {
        Bank b = new Bank();
        b.setPin(1023);
        System.out.println(b.getPin());

        b.setAccountNO("185214785586");
        System.out.println(b.getAccountNum());

        Transaction t=new Transaction();
        t.deposit(1000);
        t.withdraw(1);

    }
}
