package Book_Question;

public class wile_test {
    public static void main(String[] args) {
        StringBuffer string = new StringBuffer();
        System.out.println("Enter a String: ");
        try {
            int input;
            while ((input = System.in.read()) != '\n') {
                char c = (char)input;
                string.append(c);
            }
        } catch (Exception e) {
            System.out.println("Error in input");
        }
        System.out.println("You have entered --- ");
        System.out.println(string);
    }
}