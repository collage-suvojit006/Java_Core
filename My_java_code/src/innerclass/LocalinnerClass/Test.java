package innerclass.LocalinnerClass;

public class Test {
    public static void main(String[] args) {
        Hotel hotel = new Hotel("OYO",5,10);
        hotel.ReserverRoom("Suvojit mondal",3);
        hotel.ReserverRoom("Banty",2);

        Hotel hotel1 = new Hotel("Kashi hindu hotel",0,30);

        hotel1.ReserverRoom("Sudip Mondal",9 );
    }
}
