package examQuestionPricates;
class  Student {
    String name;
    int age;

    Student(){
        System.out.println("iam a defult constructor ");
        name = "Suvojit Mondal";
        age = 18;
        info();

    }

    // parameter constructor

    Student(String  name , int age){
        System.out.println("I am a parameter constructor ");
        this.name = name;
        this.age = age;
        info();

    }

    Student(Student s){
        System.out.println("I Am a parameter constructor");
        this.name= s.name;
        this.age = s.age;

        info();
    }


    public void info(){
        System.out.println("Name : "+ this.name + "  Age : " + this.age);
    }

}

public class TypeofConstructor {
    public static void main(String[] args) {
        Student s1 = new Student();


        Student s2  = new Student("Sudip Mondal",20);

        Student s3 = new Student(s2);

    }
}
