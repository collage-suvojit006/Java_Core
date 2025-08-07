package opps;

public class tastCar {
    public static void main(String[] args) {
//        Car honda = new Car();
//        honda.color="Red ";
//        honda.name="honda";
//        honda.model="Forchunar";
//        honda.Speed=40;
//        honda.speedInc(1);
//
//        System.out.println(honda.Speed);
//        System.out.println(honda.name);
//        System.out.println(honda.color);
//        System.out.println(honda.model);
//        System.out.println(honda.Year);
//
//        // object 2
//         Car tata = new Car();
//         tata.name="tata";
//         tata.color = "blue";
//         tata.model = "suv";
//         tata.Year = 2022;
//         tata.Speed =50;
//        System.out.println(tata.name);
//        System.out.println(tata.color);
//        System.out.println(tata.model);
//        System.out.println(tata.Year);
//        tata.speedInc(2);
//        System.out.println(tata.Speed);
//        tata.breaks(12);
//        System.out.println(tata.Speed);



                Car honda = new Car();
                honda.setColor("Red");
                honda.setName("honda");
                honda.setModel("Forchunar");
                honda.setSpeed(40); // You need to define this method
                honda.speedInc(1);  // This also needs to exist

                System.out.println(honda.getSpeed()); // Again, make sure the method exists
                System.out.println(honda.getName());
                System.out.println(honda.getColor());
                System.out.println(honda.getModel());
                System.out.println(honda.getYear()); // Create a getter for Year

                // object 2
                Car tata = new Car();
                tata.setName("tata");
                tata.setColor("Blue");
                tata.setModel("suv");
                tata.setYear(2022);    // Create a setter for Year
                tata.setSpeed(50);     // You need to write this method in Car class
                tata.speedInc(2);
                System.out.println(tata.getName());
                System.out.println(tata.getColor());
                System.out.println(tata.getModel());
                System.out.println(tata.getYear());
                System.out.println(tata.getSpeed());
                tata.breaks(12);       // This should decrease speed, so define it too
                System.out.println(tata.getSpeed());


                //object 3
                      Car toyota = new Car();
                      toyota.setName("Toyota");
                      toyota.setColor("red");
                      toyota.setModel("toyota classic 350");
                      toyota.setYear(2010);
                      toyota.setSpeed(100);

                     System.out.println(toyota.getName());
                     System.out.println(toyota.getModel());
            }
        }





