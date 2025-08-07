package EnumClass;

public enum Day {
    Sunday, Monday, Tuesday,Wednesday,Thursday,Friday,Saturday;


    public void display(){
        System.out.println("Today is " + this.name());
    }

}
