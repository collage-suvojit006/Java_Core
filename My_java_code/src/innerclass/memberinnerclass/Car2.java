package innerclass.memberinnerclass;

public class Car2 {
     private  String model;
     private  boolean isEnginerOn;

     public Car2(String model){
         this.model = model;
         this.isEnginerOn = false;

     }

    public boolean isEnginerOn() {
        return isEnginerOn;
    }

    public void setEnginerOn(boolean enginerOn) {
        isEnginerOn = enginerOn;
    }

    public String getmodel(){
         return model;
     }
}
