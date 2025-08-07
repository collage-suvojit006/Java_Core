package opps;
 class student {
              String name ;
              int age;
            student(){
                System.out.println("Hello From constructor ❤️");
                name =  "Banty";
                age =  18;
            }
            void display(){
                System.out.println("Name :" +  name);
                System.out.println("Age  : " + age );
            }

            student(String n , int a){
                System.out.println("Parameter constructor ❤️❤️❤️");
                   name = n;
                   age = a;
            }


}

public class constructorDemo{
    public static void main(String[] args) {
           student s1 = new student();
            s1.display();
            student s2 = new student("suvojit mondal" ,  19);
            s2.display();
    }
}