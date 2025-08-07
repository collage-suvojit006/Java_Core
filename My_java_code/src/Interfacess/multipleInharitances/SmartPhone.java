package Interfacess.multipleInharitances;

public class SmartPhone implements camara,musicPlayer,Phone{
    @Override
    public void tackCall(int number ) {
        System.out.println(number+" is colling  !!! zzz");
    }

    @Override
    public void CutCall() {
        System.out.println("Cut the call ");

    }

    @Override
    public void clickPhoto() {
        System.out.println("Photo is cliketed !!!");
    }

    @Override
    public void showPhotos() {
        System.out.println("All photo.......");

    }

    @Override
    public void playMusic() {
        System.out.println("Start Music ...");

    }

    @Override
    public void StopMusic() {
        System.out.println("Stop music !!");

    }

}
