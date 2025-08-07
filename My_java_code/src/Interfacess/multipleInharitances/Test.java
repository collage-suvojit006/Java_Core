package Interfacess.multipleInharitances;

public class Test {
    public static void main(String[] args) {
         SmartPhone moto = new SmartPhone();
         ///  form the Phone interface
         moto.tackCall(123456);
         moto.CutCall();
         /// form the Camara interfaces
         moto.clickPhoto();
         moto.showPhotos();
         /// from the Music Player interface
         moto.playMusic();
         moto.StopMusic();
    }
}
