package Array;

class Student {
    String name;
    int rollNo;
    double marsk;
}

public class ObjArray {
    public static void main(String[] args) {
        Student s1 = new Student();
        s1.name = "xyz";
        s1.marsk = 98;
        s1.rollNo = 10;

        Student s2 = new Student();
        s2.name = "pqr";
        s2.marsk = 99;
        s2.rollNo = 15;

        Student s3 = new Student();
        s3.name = "abc";
        s3.marsk = 90;
        s3.rollNo = 20;

        Student[] student = new Student[5];
        student[0]=s1;
        student[1]=s2;
        student[2]=s3;

        System.out.println(student[0].name);



    }
}
