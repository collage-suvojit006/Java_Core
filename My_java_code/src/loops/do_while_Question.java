package loops;

import java.util.Random;
import java.util.Scanner;

public class do_while_Question {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random ran = new Random();
        int guess;
        int randomNumber = ran.nextInt(1,101);
        int attempts=0;
        System.out.println("Wellcome to number guess Game ");
        System.out.println("Guess a Number between 1-100");
        do{
            System.out.print("Enter Guess Number :");
            guess = sc.nextInt();
            attempts++;
            if(guess>101){
                System.out.println("Plase Enter Between 1 and 100");
                break;
            }
            if(guess>randomNumber){
                System.out.println("Guess number is high Enter a low number ");
            } else if (guess<randomNumber) {
                System.out.println("Guess number is lower plases enter higher number ");

            }
            else{
                System.out.println("You have guess the right number your total attempts is :"+ attempts);
            }
        }while (guess!= randomNumber);
    }
}
