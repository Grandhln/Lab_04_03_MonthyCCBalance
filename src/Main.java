
public class Main {
    public static void main(String[] args) {

        //Declare Variables
        int ccBalance = 5000;
        double interestRate = 0.17;
        double firstMonth = (ccBalance * interestRate) + ccBalance;
        double secondMonth = (firstMonth * interestRate) + firstMonth;

        // output

        System.out.println("Credit Card balance is " + ccBalance);
        System.out.println("Monthly interest rate is " + interestRate);
        System.out.println("First month Payment due is " + firstMonth);
        System.out.println("Second month Payment due is " + secondMonth);


        }
    }
