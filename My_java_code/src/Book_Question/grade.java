package Book_Question;

public class grade {
    public static void main(String[] args) {
        int rollNumber[] = {1,2,3,4,5,6,7,8,9};
        int Marks[] = {92,89,48,32,75,60,86,75,89};
        for(int i =0 ; i<rollNumber.length;i++){
            if(Marks[i]>79){
                System.out.println(rollNumber[i] + " Honours");

            }
            else if(Marks[i]>60){
                System.out.println(rollNumber[i]+" I division");
            }
            else if(Marks[i]>50){
                System.out.println(rollNumber[i]+" II division");
            }
            else if (Marks[i]>40){
                System.out.println(rollNumber[i]+" III division");
            }
            else{
                System.out.println(rollNumber[i]+" Fail ");
            }
        }
    }
}
