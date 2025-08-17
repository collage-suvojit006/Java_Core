package Generics;

public  class ContainerGenerics<T> implements  Container<T>{
    T name;
   @Override
    public  void setName(T name){
       this.name = name;
   }
   @Override
    public T getName(){
       return name;
   }

    public static void main(String[] args) {
        ContainerGenerics<String > obj  = new ContainerGenerics<>();
        obj.setName("Banty");

        System.out.println(obj.getName());
    }

}