package opps;

class Student1{
    String Name;
    int age;
    Student1(String name , int Age ){
        System.out.println("constructor call");
        Name=name;
        age = Age;
    }
    void display(){
        System.out.println("Name : "+Name + ", Age : " + age);
    }
}

public class Java_Constructor {
    public static void main(String[] args) {
        Student1 st = new Student1("Suvojit",18);
        st.display();
    }


}
