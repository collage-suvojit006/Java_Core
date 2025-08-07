package innerclass.staticinnerclass;

public class Test {
    public static void main(String[] args) {
        Computer obj = new Computer("asus","vivobook","window");
       obj.getos().info();

       Computer.USB usb = new Computer.USB("type - C");

        usb.displayinfo();  //the is the statice class method


    }
}
