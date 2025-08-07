package loops;

import java.util.Scanner;

public class username {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String user = "";
        while (user.isEmpty()){
            System.out.print("Enter Your username : ");
            user = sc.nextLine();

        }
        if(user.contains(" ")){
            System.out.println("User not contain blanck space ");

        }
        else{
            System.out.println("Wellcome " + user);
        }

    }
}
