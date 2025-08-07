package loops.Patten;
//       ⭐ ⭐ ⭐ ⭐
//        ⭐ ⭐ ⭐
//        ⭐ ⭐
//        ⭐
import java.util.Scanner;

public class Question7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a Number : ");
        int n = sc.nextInt();
//Mathod-1
             for(int i = 1 ;i<=n;i++){
                 for(int j = 1;j<= n-i+1;j++){
                     System.out.print(" ⭐" );
                 }
                 System.out.println();
             }
  //Mathod -2
//        for(int i=1;i<=n;i++){
//            for(int j=1; j<=n+1-i;j++){
//                System.out.print((char)(j+64)+" ");
//            }
//            System.out.println();
//        }
   }
}
