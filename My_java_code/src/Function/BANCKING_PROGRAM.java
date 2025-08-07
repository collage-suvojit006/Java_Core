package Function;

import java.util.Scanner;

public class BANCKING_PROGRAM {
    static  double balance = 0;
     static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {
//       Scanner sc = new Scanner(System.in);
//        double balance=0;
        boolean isRunning = true ;
        while(isRunning){
            System.out.println("***********************************");
            System.out.println("******* Banking Program ***********");
            System.out.println("1. Show Balance ");
            System.out.println("2. Deposit");
            System.out.println("3. Withdrow");
            System.out.println("4. Exit");
            System.out.println("**************************************");
            System.out.print("Enter your choice : ");
            int choice = sc.nextInt();
            System.out.println("**************************************");

            switch(choice){
                case 1 -> showBalance();
                case 2 -> deposit();
                case 3 -> withdrow();
                case 4 -> isRunning = false;
                default -> System.out.println("Invalid choice ");
            }

        }

        System.out.println("ThankYou ❤️❤️❤️");
    }
    static void showBalance(){
        System.out.printf("You Balance : $%.2f\n",balance);
    }

    static  void deposit(){

        System.out.print("Enter the Amount : ");
        double temp =sc.nextDouble();
        if(temp<=0) {
            System.out.println("Amount not added possible ");
        }
        else {
            balance = balance + temp;
            System.out.printf("Your $%.2f is added\n", temp);
        }
    }
    static  void withdrow(){
        System.out.print("Enter the withdrowl amount :");
        double temp = sc.nextDouble();
        if(temp<=0){
            System.out.println("INvalid amount");
        }
        else if (temp> balance){
            System.out.println("insubecine Amount ");
        }
        else{
            balance-=temp;
            System.out.printf("Your withdrold amount is : $%.2f\n",temp);
            System.out.println("Avilivale Balance : "+balance);
        }
    }


}
