package WrapperClasses;

public class Basic {
    public static void main(String[] args) {
        Integer a = 5;
      //  Integer a = Integer.valueOf(10);
        int i = a;

        // ulitils mathods
        System.out.println(a.doubleValue());

        System.out.println(Integer.MAX_VALUE);
        System.out.println(Integer.max(1,23));
        System.out.println(Integer.toBinaryString(10));

        String str = "124";
        Integer x = Integer.valueOf(str);
        System.out.println(x);



        //System.out.println(a==i); // nvoke "java.lang.Integer.intValue()" because "a" is null

        Float b = 1.3f;
        Short c = 2;
        Byte d = 1;
        Long e = 100l;
        Double f = 5.6;
        Character g = 'C';
        Boolean isWrapperClass = true;
    }
}
