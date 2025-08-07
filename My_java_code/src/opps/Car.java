package opps;

public class Car {

    private String name;
    private String color;
    private String model;
    private   int  Year;
    private   int  Speed;

    public int getSpeed() {
        return Speed;
    }

    public void setSpeed(int speed) {
        Speed = speed;
    }

    public int getYear() {
        return Year;
    }

    public void setYear(int year) {
        Year = year;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }



     public void speedInc(int Increment ){
         Speed += Increment;
     }
     public void breaks(int decrement ){
         Speed -=decrement;
     }
}
