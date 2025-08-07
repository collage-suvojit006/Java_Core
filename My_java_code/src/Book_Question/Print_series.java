package Book_Question;

import java.util.Scanner;

public class Print_series {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n;
        double sum=0.0;
        System.out.print("Enter the number of Tram : ");
        n = sc.nextInt();
        for(int i =1; i<=n;i++ ){
            sum+=1.0/i;

            if(sum==1){
                System.out.print("1");
            }
            else{
                System.out.print("+ 1/"+i);
            }
        }
        System.out.printf(" 🟰 %.4f",sum);
    }
}
