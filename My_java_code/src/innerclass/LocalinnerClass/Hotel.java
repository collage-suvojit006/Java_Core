package innerclass.LocalinnerClass;

public class Hotel {
    private  String Hotelname;
    private  int totalRooms;
    private  int reserverdRooms;

    public Hotel(String Hotelname, int reserverdRooms, int totalRooms) {
        this.Hotelname = Hotelname;
        this.reserverdRooms = reserverdRooms;
        this.totalRooms = totalRooms;
    }

      public  void ReserverRoom(String guestName,int nomofRoom){
          class ReservationValidator{
                boolean validate(){
                    if(guestName==null || guestName.isBlank()){
                        System.out.println("Guest name can not be empty !");
                        return  false;
                    }
                    if(nomofRoom<0){
                        System.out.println("Room number can not nagivite !!");
                        return  false;
                    }
                    if(reserverdRooms+nomofRoom >totalRooms){
                        System.out.println("Room can not available "+guestName +" Only " + (totalRooms-reserverdRooms) + " are available !");
                        return  false;
                    }
                    return  true;
                }
          }

          ReservationValidator validator = new ReservationValidator();
          if(validator.validate()){
              reserverdRooms += nomofRoom;
              System.out.println("Reservation confirmed for " + guestName + " for " + nomofRoom+ " rooms \n Thankyou ❤️");
          }
          else{
              System.out.println("Reservation Failed 🥺");
          }
      }

}
