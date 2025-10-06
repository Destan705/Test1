import java.util.ArrayList;
import java.util.Date;

public class Airport {
    private Flight f1;
    private Flight f2;
    private Flight f3;
    private Flight f4;
    private Flight f5;
    private Flight f6;
    private Flight f7;
    private Flight f8;
    private Flight f9;
    private Flight f10;
    private Flight f11;
    private Flight f12;
    private Flight f13;
    private Flight f14;
    private Flight f15;
    private Flight f16;
    private Flight f17;
    private Flight f18;
    private Flight f19;
    private Flight f20;
    //private ArrayList<String> locations;
    private ArrayList<Flight> LofFlights;

// do the sma thing as remove depending in what you have as an input it going ot do that plane ex 1 p1 2 p2
    public Airport(){
        LofFlights = new ArrayList<>();
        Plane p1= new Plane("S", 1,"Miami","Florida");
        f1=new Flight(p1,"05/03/2025");
        LofFlights.add(f1);
        f2=new Flight(p1,"08/09/2025");
        LofFlights.add(f2);
        f3=new Flight(p1,"07/09/2025");
        LofFlights.add(f3);
        f4=new Flight(p1,"09/11/2025");
        LofFlights.add(f4);
        Plane p2= new Plane("L",2,"Berlin","London");
        f5=new Flight(p2,"02/02/2025");
        LofFlights.add(f5);
        f6=new Flight(p2,"01/05/2025");
        LofFlights.add(f6);
        f7=new Flight(p2,"07/09/2025");
        LofFlights.add(f7);
        f8=new Flight(p2,"09/11/2025");
        LofFlights.add(f8);
        Plane p3= new Plane("M",3,"Tehran","Athena");
        f9=new Flight(p3,"02/02/2025");
        LofFlights.add(f9);
        f10=new Flight(p3,"03/05/2025");
        LofFlights.add(f10);
        f11=new Flight(p3,"07/12/2025");
        LofFlights.add(f11);
        f12=new Flight(p3, "07/07/2025");
        LofFlights.add(f12);
        Plane p4= new Plane("S",5,"Istanbul","Mumbai");
        f13=new Flight(p4,"07/06/2025");
        LofFlights.add(f13);
        f14=new Flight(p4,"01/08/2025");
        LofFlights.add(f14);
        f15=new Flight(p4,"23/10/2025");
        LofFlights.add(f15);
        f16=new Flight(p4,"08/08/2025");
        LofFlights.add(f16);
        Plane p5= new Plane("S",5,"Tokyo","Baku");
        f17=new Flight(p5,"01/08/2025");
        LofFlights.add(f17);
        f18=new Flight(p5,"03/21/2025");
        LofFlights.add(f18);
        f19=new Flight(p5,"14/07/2025");
        LofFlights.add(f19);
        f20=new Flight(p5,"09/09/2025");
        LofFlights.add(f20);
        //locations= new String[5];

    }

    public void dislpayLocation(){
        String sP= "";
        String eP= "";
        for(int i=0;i<LofFlights.size();i++){
            if(!LofFlights.get(i).getP().getEndingP().equals(eP)||!LofFlights.get(i).getP().getStartingP().equals(sP)){
                sP=LofFlights.get(i).getP().getStartingP();
                eP= LofFlights.get(i).getP().getEndingP();
                System.out.println(sP+"-"+eP);
            }
        }
    }
    public Flight displayDateByLocation(String location){
        String[] l = location.split("-");
        String sP = l[0];
        String eP = l[1];
        Flight flight=null;

        for(int i=0;i<LofFlights.size();i++){
            if(LofFlights.get(i).getP().getEndingP().equals(eP)||LofFlights.get(i).getP().getStartingP().equals(sP)){
                System.out.println(LofFlights.get(i).getDate());
                flight=LofFlights.get(i);
            }
        }
        return flight;
    }
public int selectSeat(String location, String date ,int row ,int coloumn){

        row=row-1;
        coloumn=coloumn-1;
    String[] l = location.split("-");
    String sP = l[0];
    String eP = l[1];
    int seatNo =0;
    for(int i=0;i<LofFlights.size();i++){
        if(LofFlights.get(i).getDate().equals(date)&&LofFlights.get(i).getP().getEndingP().equals(eP)&&LofFlights.get(i).getP().getStartingP().equals(sP)){
            if(LofFlights.get(i).isFull()){
                if(!LofFlights.get(i).isOccupied(row ,coloumn)){
                    LofFlights.get(i).getSeat()[row][coloumn]="O";
                    System.out.println("Booking complete");
                    seatNo=i+1;
                    return seatNo;

                }else{
                    throw new ArrayIndexOutOfBoundsException("This array is already selected please choose again");
                }
            }else{
                throw new ArrayIndexOutOfBoundsException("The array is full");
            }
        }
    }
    return seatNo;
}

public void displayAllDate(){
    ArrayList<String> dateList = new ArrayList<>();
    for(int i=0;i<LofFlights.size();i++){
        if(!dateList.contains(LofFlights.get(i).getDate())){
            dateList.add(LofFlights.get(i).getDate());
            System.out.println(LofFlights.get(i).getDate());
        }
    }
}
public Flight displayLocationByDate(String date){
        int count =0;
        Flight flight=null;

    for(int i=0;i<LofFlights.size();i++){
        if(LofFlights.get(i).getDate().equals(date)){
            System.out.println(LofFlights.get(i).getP().getStartingP()+"-"+LofFlights.get(i).getP().getEndingP());
            count++;
            flight=LofFlights.get(i);
        }
    }
    return flight;
}

    public ArrayList<Flight> getLofFlights() {
        return LofFlights;
    }

    public void RemovingPassenger(int seatNo) {
        seatNo--;
        if (seatNo < 10) {
            for (int i = 0; i <= seatNo; i++) {
                if (i == seatNo) {
                    LofFlights.get(i).getSeat()[0][i] = "";
                }
            }
        } else if (seatNo > 10) {
            seatNo = seatNo - 10;
            for (int i = 0; i <= seatNo; i++) {
                if (i == seatNo) {
                    LofFlights.get(i).getSeat()[0][i] = "";
                }
            }
        }
    }


}
