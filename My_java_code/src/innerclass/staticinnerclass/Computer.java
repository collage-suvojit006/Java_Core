package innerclass.staticinnerclass;

public  class  Computer {
    private  String brand;
    private  String model;

    private  OperatingSystem os;

    public Computer(String brand, String model , String osname)   {
        this.brand = brand;
        this.model = model;
        this.os = new OperatingSystem(osname);

    }
    public OperatingSystem getos(){
        return os;
    }

     class OperatingSystem {
      private  String osname;

       public OperatingSystem(String osname){
              this.osname = osname;
       }

       public void info(){
           System.out.println("Computer band :" + brand + "Computer Model : " + model + " Os name : " + osname);
       }

    }

    static  class  USB {
        private  String type;
        public USB(String type){
              this.type = type;
        }
        public void displayinfo(){
            System.out.println("USB Type : " + type);
        }

    }

}
