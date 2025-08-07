package EnumClass;

public class Test {
    public static void main(String[] args) {
       Day monday = Day.Monday;
        System.out.println(monday);
        System.out.println(Day.Sunday);
        int index =  monday.ordinal();
        System.out.println(index);
        System.out.println(monday.name());

        Day enumDay = Day.valueOf("Sunday");
        System.out.println(enumDay);


        Day[] values = Day.values();
        System.out.println("All Days ............");
        for( Day days : values){
            System.out.print(days + " ");
        }
        System.out.println();


        ///  access the enum class methods

           Day firday = Day.Friday;

           firday.display(); // access method




        /// / upperDay Enum class Test
        UpperDay tuesday =  UpperDay.Tuesday;

        System.out.println(tuesday);
        System.out.println(tuesday.getUpperCass());
        System.out.println(tuesday.getBengaliName());



    }
}
