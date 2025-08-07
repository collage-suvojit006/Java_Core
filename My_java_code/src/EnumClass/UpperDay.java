package EnumClass;

public enum UpperDay {
    Sunday("SUNDAY","Robi Bar"),
    Monday("MONDAY","Som Bar"),
    Tuesday("TUESDAY","Mongol Bar"),
    Wednesday("WEDNESDAY","Bothed Bar"),
    Thursday("THURSDAY","Brishapoti Bar"),
    Friday("FIRDAY" ,"Sakuru bar"),
    Saturday("SATURDAY","Sony Bar");

    private  String Upper;
    private  String bengali;

    private  UpperDay(String upper,String bengaliName ){
        System.out.println("Our Constructor is call...");
        this.Upper = upper;
        this.bengali = bengaliName;
    }

    public String  getUpperCass(){
        return  Upper;
    }

    public String getBengaliName(){
        return bengali;
    }


}
