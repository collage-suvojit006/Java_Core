package opps.FourPiler.multilevelInherutance;

public class GreatGrandParent {
    private String fistname;
    private String Lastname ="Mondal";
    private int age;

     GreatGrandParent(){
         System.out.println("I am form Greant GrandParent ");
     }
    public String getFistname() {
        return fistname;
    }

    public void setFistname(String fistname) {
        this.fistname = fistname;
    }
    public String getLastname(){
        return  Lastname;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getFullName(){
         if(getFistname()==null){
             System.out.println("Place enter first name first then return the full name");
             return null;
         }
           return  (getFistname()+ " "+getLastname());
    }

    public void GreatGrandParentpropary(){
        System.out.println("i have a land ");
    }
}
