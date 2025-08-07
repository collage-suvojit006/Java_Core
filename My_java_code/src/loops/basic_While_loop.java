package loops;

import java.util.Scanner;

public class basic_While_loop {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String name = "";
        while(name.isEmpty()){
            System.out.print("Enter Your Name : ");
            name = sc.nextLine();

        }
        System.out.println("Hello " + name);
    }

}
