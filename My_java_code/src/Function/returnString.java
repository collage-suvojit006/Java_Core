package Function;

public class returnString {
    public static void main(String[] args) {
      String result =   fullname("SUVOJIT" , "MONDAL");
        System.out.println(result);
    }
    static String fullname(String name , String lastName){
        return name + " " + lastName + " You are a programmer❤️";
    }
}
