package opps.FourPiler;
class Father{
           public void gethouse(){
               System.out.println(" i have a house for my chlidens  ");
           }

}

class boy extends  Father{
        public void getname(){
            System.out.println("I name is banty ");
        }
        public void getstandat(){
            System.out.println("i am stadying  at secend year in CST ");
        }

}

 class girl extends  Father{
     public void getname(){
         System.out.println("my name is bulti ");
     }
     public void getstandat(){
         System.out.println("i am stadying  at  class 5 ");
     }
 }

public class HierarchicalInheritance {
    public static void main(String[] args) {

         boy banty = new boy();
         banty.getname();
         banty.getstandat();
         banty.gethouse();

         girl bulti = new girl();
         bulti.getname();
         bulti.getstandat();
         bulti.gethouse();


    }
}
