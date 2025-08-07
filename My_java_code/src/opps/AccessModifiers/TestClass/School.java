package opps.AccessModifiers.TestClass;

public class School {
    private  static  School  SysampurSchool;
    private  School(){

    }

    public static  School getInstance(){
        if(SysampurSchool == null){
            SysampurSchool = new School();
        }
        return  SysampurSchool;
    }
}
