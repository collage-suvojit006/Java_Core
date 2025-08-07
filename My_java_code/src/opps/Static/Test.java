package opps.Static;

public class Test extends  Student {

//    @Override                                 can not access becuses the mathod is final
//    public void totalbooks() {
//        super.totalbooks();
//    }

    public static void main(String[] args) {
        Student student1 = new Student();
        student1.setName("Suvojit Mondal");                /// access the mathod is define in class the not static
                                                              ///are acces by the the object but the static mathod
                                                               /// access by static mathod or variable using class
        student1.setRollNO(10);
        System.out.println(student1.getSchoolName());
        System.out.println(Student.getSchoolName());
        student1.toString();


        System.out.println(Student.count); ///access static Variable by class
         Student.TotalStudent(); /// access Static Mathod  by class
        /// carted more student
        Student student2 = new Student();
        Student student3 = new Student();
        Student student4 = new Student();
        Student student5 = new Student();
        Student student6 = new Student();

        Student.TotalStudent();

        System.out.println(Student.count);
        System.out.println(Student.Pi);
        System.out.println(student1.toString());








    }
}
