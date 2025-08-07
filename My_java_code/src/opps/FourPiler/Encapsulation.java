package opps.FourPiler;

 class Student{
   private String name;
     private int rollNo;
     private  int marks;

     public int getMarks() {
         return marks;
     }

     public void setMarks(int marks) {
         if(marks>100){
             System.out.println("Invalid Marks (marks mustbe under 100)");
         }
         else{
               this.marks = marks;
         }
     }

     public void setName(String name ){
         this.name = name;
     }
     public String getName(){
         return this.name;
     }

     public void setRollNo(int rollNo){
         if(rollNo>70){
             System.out.println("Invalid roll Number !!");
         }
          else{
              this.rollNo = rollNo;
         }
     }
    public int getRollNo(){
         return  this.rollNo;
     }
}

class Bank{
     private long accountNo;
    private String name;
    private double balance;

    public void setAccountNo(long accountNo){
        this.accountNo = accountNo;
    }
    public long getAccountNo(){
        return accountNo;

    }
    public  void setName(String name){
       if(this.name == null){
           this.name  = name;
       }
       else{
           System.out.println("Name is already fill");
       }
    }
    public String getName(){
        return name;
    }
    public void deposit(double n){
        if(n<0){
            System.out.println("Invalid Amount ");
        }
        else{
             balance+=n;
            System.out.println(n+ " Amount is Added ");
        }
    }
    public void withdrow(double n){
         if(n<=0 || n>balance){
             System.out.println("INvalid amount or insiffising amount !!");
         }
         else{
               balance-=n;
             System.out.println(n + " withdrow Seccessfully !!");
         }

    }

    public double chackbalance(){
        return  balance;
    }

}

public class Encapsulation {
    public static void main(String[] args) {
      ///  Student Class
        Student s1 = new Student();
        s1.setName("Suvojit mondal");
        System.out.println("Name :"+s1.getName());
        s1.setRollNo(10);
        System.out.println("Roll Number : "+s1.getRollNo());
        s1.setMarks(99);
        System.out.println("Marks : "+s1.getMarks());

        Student s2 = new Student();
        s2.setName("Sudip Mondal");
        s2.setMarks(80);
        s2.setRollNo(60);
        System.out.println("Name :"+s2.getName());
        System.out.println("Roll Number : "+s2.getRollNo());
        System.out.println("Marks : "+s2.getMarks());

        ///  Bank Class

        Bank c1 = new Bank();
        c1.setName("Banty Mondal");
        System.out.println(c1.getName());
       // c1.setName("xyx abc");  name is allready full
        c1.setAccountNo(234567865);
        System.out.println("Account NO : " +   c1.getAccountNo());
        c1.deposit(1000);
        System.out.println(c1.chackbalance());
       // c1.withdrow(1001) or c1.withdrow(0)   INvalid amount or insiffising amount !!
        System.out.println(c1.chackbalance());

    }
}
