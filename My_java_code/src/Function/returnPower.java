package Function;

import java.util.Scanner;

public class returnPower {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Eneter 1 number : ");
        int a = sc.nextInt();
        System.out.print("Eneter 2 number : ");
        int b = sc.nextInt();
        power(a,b);
    }

    public static void power(int a,int b){
        System.out.println(a + " raste to the power " + b +" :"+ Math.pow(a,b));
        return;
    }
}
