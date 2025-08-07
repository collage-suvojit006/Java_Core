package opps.FourPiler.multilevelInherutance;

public class Test {
    public static void main(String[] args) {
       // child object
        Child child = new Child();
        child.setFistname("Banty");
        System.out.println(child.getFullName());
        child.grandparentmathod();
        child.GreatGrandParentpropary();   /// from great grand parent
        child.grndparentpropaty();     /// from grandparent
        child.parentpropary();     ///  from parent
        child.childpropaty();     ///  from my propryte



        ///  parent object
        Parent parent = new Parent();
        parent.setFistname("KashiNath");
        System.out.println(parent.getFullName());
         parent.grandparentmathod();
        // grendparent object

        Grandparent grandparent = new Grandparent();
        grandparent.grandparentmathod();

        // great grandparent object

        GreatGrandParent  greatGrandParent = new GreatGrandParent();
      //  greatGrandParent.

    }
}
