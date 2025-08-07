package String_in_Java;

public class StringMathod {
    public static void main(String[] args) {
        String name  = "Suvojit mondal";
//        int size= name.length();
//        char c = name.charAt(5);
//        String name2 = new String("Suvojit mondal");

//        String name2 = "Suvojit Mondal";
//        System.out.println(name.equals(name2));
//        System.out.println(name.equalsIgnoreCase(name2));
//
//        String str1 ="remote";
//        String str2 = "car";
//        System.out.println('c'+0);
//        System.out.println('r'+0);
//        System.out.println(str1.compareTo(str2));    // compear the frist char assi value the return the compuer value





        String str1 = "Anupoma Ghosh";
        System.out.println(str1.toUpperCase());
        System.out.println(str1.toLowerCase());
        System.out.println(str1.replace("Anupom","Banry"));
        String substring = str1.substring(0,6);
        System.out.println(substring);

        int a = 10;
        String s= String.valueOf(a);
        System.out.println(s);




    }
}
