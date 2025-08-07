package Basic_java;

public class newSwitch {
    public static void main(String[] args) {

        String day = "Monday";
        String result = "";
//        result = switch (day) {
//            case "Saturday", "Sunday" -> "6am";
//            case "Monday" -> "8am";
//            default -> "7am";
//        };

        result = switch (day) {
            case "Saturday", "Sunday" : yield "6am";
            case "Monday" : yield  "8am";
            default : yield  "7am";
        };
        System.out.println(result);
    }
}

