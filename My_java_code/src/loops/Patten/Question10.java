package loops.Patten;

import java.util.Scanner;
//        1
//        0 1
//        1 0 1
//        0 1 0 1
//        1 0 1 0 1
public class Question10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number : ");
       int  n  =  sc.nextInt();

       for(int i=1;i<=n;i++){
           for(int j=1;j<=i;j++){
//              Mathod-1
//               if(i%2!=0){
//                   if(j%2!=0){
//                       System.out.print("1 ");     /// only for odd line
//                   }
//                   else{
//                       System.out.print("0 ");
//                   }
//               }
//               else{
//                   if(j%2==0) System.out.print("1 ");
//                   else System.out.print("0 ");
//               }
//              Mathod-2
//               if((i%2==0 && j%2==0) || (i%2!=0 && j%2!=0)){
//                   System.out.print("1 ");
//               }
//               else {
//                   System.out.print("0 ");
//               }
               //Mathod-3

               if((i+j)%2==0) System.out.print("1 ");   // odd number + odd number == even number
               else System.out.print("0 ");             // even number +even number == even number

           }
           System.out.println();
       }
    }
}
