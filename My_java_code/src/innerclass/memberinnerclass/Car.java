package innerclass.memberinnerclass;

public class Car {
     private  String model;
     private boolean isEngineOn = false;

     public Car(String model){
         this.model = model;
         this.isEngineOn = false;
     }

       class Engine{
          private  String enginerColor;
           void start(){
               if(!isEngineOn){
                  isEngineOn = true;
                  System.out.println(model + "Engine started !!");
              }
              else{
                  System.out.println(model + " Engine is allrady on ");
              }
          }

          void stop(){
              if(isEngineOn){
                  isEngineOn = false;
                  System.out.println(model+ "engine is stop");
              }
              else{
                  System.out.println(model + "Engine is alrady stop");
              }
          }

          class EnginePart{
               void  setcolor(String color){
                   enginerColor = color;
                   System.out.println(color + " is set in engine !!");
               }

                String  getcolor(){
                   return  enginerColor;
               }

              public static  void StaticMthod(){
                  System.out.println("he are in static mathod ");
              }
          }



       }


}
