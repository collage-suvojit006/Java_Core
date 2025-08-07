package Javaif;
import java.util.*;
public class rock_paper_scissor {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random ran = new Random();
        int user, compuert;
        compuert = ran.nextInt(1,4);
        System.out.println("************ Wellcome The Game **************");
        System.out.print("Enter your choice: (1 for Rock, 2 for Paper, 3 for Scissors)  :");
         user= sc.nextInt();;
        System.out.print ("Your Choice : ");
         switch (user){
             case 1:
                 System.out.println("Rock");
                 break;
             case 2:
                 System.out.println("Paper");
                 break;
             case  3:
                 System.out.println("Scissors");
                 break;

             default:
                 System.out.println("invalid choice");
                 return;
         }



         // computer choice
        System.out.print("Computer Choice : ");
        switch (compuert) {
            case 1:
                System.out.println("Rock");
                break;
            case 2:
                System.out.println("Paper");
                break;
            case 3:
                System.out.println("Scissors");
                break;
        }

             // calculet winnar

            if(compuert == user){
                System.out.println("It's a tie!");
            }
           else if((user==1 && compuert==3)||(user==2 && compuert==1) || (user==3 && compuert==2)){
                System.out.println("You won 😍😍😍😍😍");
            }
           else{
                System.out.println("You loss 😭😭😭");
            }



    }
}
