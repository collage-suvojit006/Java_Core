package opps;

public class Retangle {
    int langth;
    int width;

    public static void main(String[] args) {
        Retangle rg = new Retangle();
        int a = rg.langth = 10;
        int b = rg.width = 20;

        rg.getdata(30, 40);
        System.out.printf("%d %d\n", a, b);
        System.out.printf("%d %d \n", rg.langth, rg.width);
        System.out.printf("%d %d\n", a, b);
    }

    void getdata(int x, int y) {
        langth = x;
        width = y;
    }
}

