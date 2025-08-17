package Generics;

interface Printable {
    void print();
}

interface MYInterface {
    void info();
}

class MyNumber extends Number implements Printable, MYInterface {
    private final int value;

    MyNumber(int value) {
        this.value = value;
    }

    @Override
    public void info() {
        System.out.println("It is the second interface, value: " + value);
    }

    @Override
    public void print() {
        System.out.println("MyNumber : " + value);
    }

    @Override
    public int intValue() {
        return value;
    }

    @Override
    public long longValue() {
        return value;
    }

    @Override
    public float floatValue() {
        return value;
    }

    @Override
    public double doubleValue() {
        return value;
    }

    public int getValue() {
        return value;
    }
}

class Boxx<T extends Number & Printable & MYInterface> {
    private T item;

    Boxx(T item) {
        this.item = item;
    }

    public void display() {
        item.print();
        item.info();
    }
}

public class MultipleBoundaryType {
    public static void main(String[] args) {
        MyNumber myNumber = new MyNumber(10);
        Boxx<MyNumber> number = new Boxx<>(myNumber);
        number.display();
    }
}


