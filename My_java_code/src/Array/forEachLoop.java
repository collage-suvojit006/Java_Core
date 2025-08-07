package Array;
import java.util.Arrays;

import java.util.Scanner;

public class forEachLoop {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[] names = new String[3];
        System.out.println("Enter Three Student Name  : ");
        for(int i=0;i<names.length;i++) {
            names[i] = sc.nextLine();
        }
//        for (datatype variable : arrayOrCollection) {
//            // code to be executed
//        }

        Arrays.sort(names);
        for(String name : names){
            System.out.print(" " + name);
        }
    }
}
