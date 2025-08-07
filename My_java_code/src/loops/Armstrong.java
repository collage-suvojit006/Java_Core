package loops;

import java.util.Scanner;

public class Armstrong {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Armstrong number between 1 and 9999 are : ");

         for(int n =1; n <= 99999 ; n++){

           int digitcount = NumberofDigit(n);
           int sum = 0 ;
           int lastdig=0;
           int temp = n;

           while(temp>0){

               lastdig =  temp % 10 ;
               sum  += Math.pow(lastdig, digitcount);
               temp = temp / 10;

               if(n == sum ){
                   System.out.print( n +" ");
               }

           }
         }

    }

    public  static  int  NumberofDigit(int n){
        int count=0;
        while (n>0){
              n = n/10;
               count++;
           }
        return  count;
    }
}
