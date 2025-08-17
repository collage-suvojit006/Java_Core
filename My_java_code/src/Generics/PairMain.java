package Generics;

public class PairMain {
    public static void main(String[] args) {
        KeyPair<String, Integer> info = new KeyPair<>("Age ", 18);

        System.out.println(info.getKey());
        System.out.println(info.getValue());
        info.getPair();
    }
}
