package loops.Patten;
import java.util.Scanner;
//*       *
//        *   *
//        *
//        *   *
//        *       *
public class Question13 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n ;
        System.out.print("Enter a number : ");
        n = sc.nextInt();

        for(int i=1;i<=n;i++){
            for(int j=1;j<=n;j++){
                if ((i == j) || (j == (n + 1) - i)) {
                    System.out.print("* ");
                }
                else{
                    System.out.print("  ");
                }
            }
            System.out.println();
        }
    }
}
