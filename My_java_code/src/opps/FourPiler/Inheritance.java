package opps.FourPiler;

class  parent{
    private String sunname;
   private String  skinColor;
   private int  propratyAmount;

    public String getSunname() {
        return sunname;
    }

    public void setSunname(String sunname) {
        this.sunname = sunname;
    }

    public int getPropratyAmount() {
        return propratyAmount;
    }

    public void setPropratyAmount(int propratyAmount) {
        this.propratyAmount = propratyAmount;
    }

    public String getSkinColor() {
        return skinColor;
    }

    public void setSkinColor(String skinColor) {
        this.skinColor = skinColor;
    }


}
class  child extends  parent{
   private String Fristname;
   private String skinColor;
     @Override
    public String getSkinColor() {
        return skinColor;
    }
@Override
    public void setSkinColor(String skinColor) {
        this.skinColor = skinColor;
    }

    public void setSkinColorParent(String skinColor){
        super.setSkinColor(skinColor);  // ✅ calls parent's setter
    }
    public  String  getSkinColorParent(){
        return  super.getSkinColor(); //  ✅ calls parent's getter
    }


    public void setFristname(String name){
         this.Fristname = name;
     }
     public String getFristname(){
         return Fristname;
     }
     public String getfullName(){
         return  (getFristname() +" "+ getSunname());
     }


}
public class Inheritance {
    public static void main(String[] args) {
         child c = new child();
         c.setSunname("Mondal");
         c.setFristname("Suvojit");
        System.out.println(c.getfullName());
        c.setSkinColor("forsa");
        System.out.println(c.getSkinColor());
        System.out.println();


//        // parent class
//         parent p = new parent();
//         p.setSkinColor("Kalo");

         // how to access parent skincolor using child object
           c.setSkinColorParent("kalo");
        System.out.println(c.getSkinColorParent());


    }

}
