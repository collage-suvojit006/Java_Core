package opps;
class Pen{
    String color;
    String type;
    public void write(){
        System.out.println("Writing Something");
    }
    public void printColor(){
        System.out.println(this.color);
    }
}
class Student{
    int age;
    String name;
    public void printInfo(){
        System.out.println("Name :" + this.name);
        System.out.println("Age :" + this.age);
    }
}

public class OOPS {
    public static void main(String[] args) {
        Pen pen1 = new Pen();
        Pen pen2 = new Pen();
        pen1.color = "Blue";
        pen1.type= "gel";
        pen2.color="red";
        pen2.type = "Ball pen";
        pen1.write();
        pen1.printColor();
        pen2.printColor();


        // student class

         Student st = new Student();
         st.name="Suvojit Mondal";
         st.age = 18;

         Student st2 = new Student();
         st2.name = "sumon sana ";
         st2.age = 22;
         st2.printInfo();
        st.printInfo();
    }
}
