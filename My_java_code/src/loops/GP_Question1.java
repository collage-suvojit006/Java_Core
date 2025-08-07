package loops;
//GP -1,2,4,8,16,32,64...n

import java.util.Scanner;

public class GP_Question1 {
    public static void main(String[] args) {
//     without formula
        Scanner sc = new Scanner(System.in);
        int n,value=0;
        System.out.print("Enter a number of trms : ");
        n = sc.nextInt();
        for(int i=1;i<=n;i++){
            System.out.printf(" %d",(int)Math.pow(2,value));
            value++;
        }
    }
}
