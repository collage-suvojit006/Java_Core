package loops.Patten;

import java.util.Scanner;
//       💫💫💫💫💫
//        💫💫💫💫💫
//        💫💫💫💫💫
//        💫💫💫💫💫
public class Question1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int m,n;
        System.out.print("Enter a number of Rows : ");
        m = sc.nextInt();
        System.out.println("Enter Number Star in each row : ");
        n = sc.nextInt();
        for(int i=1;i<=m;i++){
            for(int j =1;j<=n;j++){
                System.out.print("💫");
            }
            System.out.print("\n");
        }
    }

}
