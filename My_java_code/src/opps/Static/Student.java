package opps.Static;

public class Student  extends Object{
    public static int count = 0;    /// static  variable
    private int rollNO;
    private static String name;
    private  static final String SchoolName = "Shyampur High School ";
    public static final  double Pi = 3.145;

    public Student() {
        count++;            /// the constructor count the number of student in the class
    }

    static  {
        System.out.println("Hello form static ");
        System.out.println("🌎🌎🌎🌎🌎🌎🌎🌎🌎🌎🌎");
    }

    public static void TotalStudent(){
        System.out.println("Total Student : " + count);
    }

    public  static String getSchoolName() {
        return SchoolName;
    }

    public int getRollNO() {
        return rollNO;
    }

    public void setRollNO(int rollNO) {
        this.rollNO = rollNO;
    }

    public static String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    /// access the mathod is define in class the not static
    ///are acces by the the object but the static mathod
    /// access by static mathod or variable using class

    @Override
    public String toString() {
        return getName();
    }

    ///  final mathod

     public final   void totalbooks(){
         System.out.println("7 books ");

     }




}
