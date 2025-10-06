import java.util.ArrayList;
import java.util.Scanner;
import java.time.localDate;
public class Passenger
{   private int passportNumber;
    private String gender;
    private String name;
    private  localDate birthday;
    private ArrayList<Integer> seatNo;
    private ArrayList<Flight> LofFlight;

    public Passenger(){
        this.passportNumber=passportNumber;
        this.gender=gender;
        this.name=name;
        this.birthday=birthday;
        seatNo= new ArrayList<>();
        LofFlight = new ArrayList<>();
    }

    public ArrayList<Flight> getLofFlight() {
        return LofFlight;
    }

    public ArrayList<Integer> getSeatNo() {
        return seatNo;
    }

    public void setPassportNumber(int passportNumber) {
        this.passportNumber = passportNumber;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public void setBirthday(int birthday) {
        this.birthday = birthday;
    }

    public void setName(String name) {
        this.name = name;
    }



}
