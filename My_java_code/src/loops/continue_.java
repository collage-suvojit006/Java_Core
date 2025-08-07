package loops;

public class continue_ {
    public static void main(String[] args) {
        for (int i = 0; i < 100; i++) {
            System.out.println("hello");
            if(i%2!=0) continue;
            System.out.println(i);

        }
    }
}
