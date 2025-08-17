package Generics;

public class KeyPair<K, V> {
     private K key;
     private V value;
       KeyPair(K key , V value){
             this.key = key;
             this.value= value;
       }

       public K getKey(){
           return  key;
       }
       public  V getValue(){
           return value;
       }

       public void getPair(){
           System.out.println("Key : " +key  + " Value : " + value);
    }
}
