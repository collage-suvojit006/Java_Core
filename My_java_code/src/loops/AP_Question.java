package loops;

import java.util.Scanner;

//AP - 1,3,5,7,9,11,13,15...n
//using formula a+(n-1)*d
// a= frist trem d= command differcent
public class AP_Question {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n;
        System.out.print("Enter Number of thrms : ");
        n = sc.nextInt();
//        int ap=1;
//        for(int i=1;i<=n;i++){
//            System.out.print(" "+ap);
//            ap=ap+2;
//        }
        for(int i=1;i<=2*n-1;i=i+2){
            System.out.print(" "+i);
        }
    }
}
