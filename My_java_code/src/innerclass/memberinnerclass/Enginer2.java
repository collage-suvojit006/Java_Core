package innerclass.memberinnerclass;

 public class Enginer2 {

    private Car2 car2;

    public Enginer2(Car2 car2) {
        this.car2 = car2;
    }


    public void start() {
        if (!car2.isEnginerOn()) {
            car2.setEnginerOn(true);
            System.out.println(car2.getmodel() + "Engine started !!");
        } else {
            System.out.println(car2.getmodel() + " Engine is allrady on ");
        }
    }

    public void stop(){
        if(car2.isEnginerOn()){
          car2.setEnginerOn(false);
            System.out.println(car2.getmodel() + "Enginer is stop");
        }
        else{
            System.out.println(car2.getmodel() + "Enginer is alrady stop ");
        }
    }
}






