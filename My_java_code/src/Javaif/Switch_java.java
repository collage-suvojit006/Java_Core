package Javaif;

import java.util.Scanner;

public class Switch_java {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the day of the week : ");
        String day = sc.nextLine();

        switch (day){
            case "Monday","Tuesday","Wednesday","Thursday","Friday" -> System.out.println("It is a Weekday 🥺");
            case "Saturday","Sunday" -> System.out.println("It is a Weekend 😍");
            default -> System.out.println("Enter a valid day ");
        }
    }
}
