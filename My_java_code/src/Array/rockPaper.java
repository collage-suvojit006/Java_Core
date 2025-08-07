package Array;

import java.util.Random;
import java.util.Scanner;

public class rockPaper {
    public static void main(String[] args) {
        // declear variable
        Scanner sc = new Scanner(System.in);
        Random ran = new Random();
        String Choices[] = {"rock","paper", "scissors"};
        String usrChoice;
        String computerChoice;
        String ispaly="yes" ;
        int score=0, totalpay=0;


       do{
           //cet choice from user
           System.out.print("Enter your choice(rock , paper ,scissors) : ");
           usrChoice = sc.nextLine().toLowerCase();
           if(!usrChoice.equals("rock")&& !usrChoice.equals("paper") && !usrChoice.equals("scissors")){
               System.out.println("Invalid choice !!!");
               continue;
           }


           //created a random Choice by computer
           computerChoice  = Choices[ran.nextInt(3)];
           System.out.println("Computer choice : " + computerChoice);

           // check win condition
           if((usrChoice.equals("rock") && computerChoice.equals("scissors")) ||
                   (usrChoice.equals("paper") && computerChoice.equals("rock")) ||
                   (usrChoice.equals("scissors") && computerChoice.equals("paper"))){
               System.out.println("You are Win 😍😍");
               score++;
           }
           else if (usrChoice.equals(computerChoice)){
               System.out.println("Game is Tie 🙂🙂🙂");
           }
           else{
               System.out.println("You are Loss 🥺🥺🥺");
           }
           totalpay++;



           //ask to user paly again

           System.out.print("You whant Pay again : (yes/no) : ");
           ispaly = sc.nextLine().toLowerCase();
       }while(ispaly.equals("yes"));


        // goodbye massage

        System.out.println("Thankyou for playing your total secor is  "+ score + " out of " + totalpay +" Playing ");
    }
}
