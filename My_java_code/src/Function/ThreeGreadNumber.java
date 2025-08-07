package Function;

import java.util.Scanner;

public class ThreeGreadNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double a= sc.nextDouble();
        double b = sc.nextDouble();
        double c = sc.nextDouble();

        System.out.println("Max Number : "+Math.max(a,Math.max(b,c)));
    }
}
