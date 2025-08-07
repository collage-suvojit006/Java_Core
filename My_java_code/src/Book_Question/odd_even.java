package Book_Question;

public class odd_even {
    public static void main(String[] args) {
        int number[] = {20,14,37,54,87,90,28,94};
        int odd=0 , even=0;
        for (int i = 0; i <number.length; i++) {
            if(number[i] % 2 ==0){
                even +=1;
            }else{
                odd+=1;
            }

        }
        System.out.println("Even Number :"+ even  + "\n Odd Number :" + odd);
    }
}
