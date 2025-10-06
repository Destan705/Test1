import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.Scanner;
import java.lang.*;
import java.time;
// add comments

public class ReservationSystem {
    HashMap<String, String> UPList;
    Passenger p;

    public ReservationSystem(){
        UPList= new HashMap<>();
        p= new Passenger();


    }


    public void Registration() {
        // Creating a passenger object
        Scanner scanner = new Scanner(System.in);// handle input and output  in main
        System.out.println("What is passport number");
        int passport = scanner.nextInt();
        p.setPassportNumber(passport);
        System.out.println("What is your name?");
         scanner.nextLine();
        String name = scanner.nextLine();
        p.setName(name);
        System.out.println("What is your gender? Your answer should be women, men or other with lower case");
        String gender = scanner.nextLine();
        if (!gender.equals("women") && !gender.equals("men") && !gender.equals("other")) {
            throw new IllegalArgumentException("you can not register anything other than women, men or other ");
        }
        p.setGender(gender);
        System.out.println("What is your birthday? use / , and write it in DD/MM/YYYY");
        String birthday = scanner.nextLine();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        LocalDate BirthDate = LocalDate.parse(birthday, formatter);
        System.out.println("What would you like your username to be?");
        String username = scanner.nextLine();
        System.out.println("The password should have more than 6 Characters");
        System.out.println("The password can not contain ; :");
        System.out.println("What would your password to be?");
        String password = scanner.nextLine();
        if(password.length()<6||password.contains(";")||password.contains(":")){
            throw new IllegalArgumentException("Try to make a password according to the given rules");
        }
        UPList.put(username,password);
        Login();
    }
    public void Login(){
        Scanner scanner = new Scanner(System.in);
        System.out.println("Do you have an account with us? yes or no");
        String answer = scanner.nextLine();
        if(answer.equals("yes")){
            try {
                System.out.println("username:");
                String username = scanner.nextLine();
                System.out.println("Password:");
                String password = scanner.nextLine();
                if (UPList.get(username).equals(password)) {
                    System.out.println("Please choose one of the following options");
                    System.out.println("1:Reserve a flight");
                    System.out.println("2:Cancel a flight");
                    String answer1 = scanner.nextLine();
                    if(answer1.equals("1")){
                        Reservation();
                    } else if (answer1.equals("2")) {
                        Cancel();
                    }
                } else {
                    throw new IllegalArgumentException("The password or username is wrong or non-exisistant");
                }
            } catch (RuntimeException e) {
                throw new RuntimeException(e);
            }


        } else if (answer.equals("no")) {
            Registration();

        }else {
            throw new IllegalArgumentException("inputs could only be yes or no");
        }
    }

    public void Reservation() {
        int seatNoInt = 0;
        Integer seatNoInteger;
        Flight flight = null;
        Scanner scanner = new Scanner(System.in);
        System.out.println("How would you like to search? By location or date?");
        String answer = scanner.nextLine();
        if(answer.equals("location")){
            Airport airport = new Airport();
            airport.dislpayLocation();
            System.out.println("Which location would like to go?");
            String location = scanner.nextLine();
            flight=airport.displayDateByLocation(location);
            p.getLofFlight().add(flight);
            System.out.println("Which date would like to go?");
            String date = scanner.nextLine();
            String[] l = location.split("-");
            String sP = l[0];
            String eP = l[1];
            for(int i=0;i<airport.getLofFlights().size();i++){
                if(airport.getLofFlights().get(i).getDate().equals(date)&&airport.getLofFlights().get(i).getP().getEndingP().equals(eP)&&airport.getLofFlights().get(i).getP().getStartingP().equals(sP)){
                    System.out.println("The plane is 10 coloumns long and it has "+Integer.toString(airport.getLofFlights().get(i).getSeatLenght())+" rows.");
                }
            }
            System.out.println("Which row  would like to sit?");
            int row = scanner.nextInt();
            System.out.println("Which coloumn  would like to sit?");
            int coloumn = scanner.nextInt();
            seatNoInt=airport.selectSeat(location, date ,row ,coloumn);
            seatNoInteger = Integer.valueOf(seatNoInt);
            p.getSeatNo().add(seatNoInteger);

        }else if(answer.equals("date")){
            Airport airport = new Airport();
            airport.displayAllDate();
            System.out.println("Which date would you like to go?");
            String date = scanner.nextLine();
            flight=airport.displayLocationByDate(date);
            System.out.println("Which location would like to go?");
            String location = scanner.nextLine();
            String[] l = location.split("-");
            String sP = l[0];
            String eP = l[1];
            for(int i=0;i<airport.getLofFlights().size();i++){
                if(airport.getLofFlights().get(i).getDate().equals(date)&&airport.getLofFlights().get(i).getP().getEndingP().equals(eP)&&airport.getLofFlights().get(i).getP().getStartingP().equals(sP)){
                    System.out.println("The plane is 10 coloumns long and it has "+Integer.toString(airport.getLofFlights().get(i).getSeatLenght())+" rows.");
                }
            }
            System.out.println("Which row  would like to sit?");
            int row = scanner.nextInt();
            System.out.println("Which coloumn  would like to sit?");
            int coloumn = scanner.nextInt();
            seatNoInt = airport.selectSeat(location, date ,row ,coloumn);
            seatNoInteger = Integer.valueOf(seatNoInt);
            p.getSeatNo().add(seatNoInteger);
        }
        System.out.println("Would you like to make another reservation? answer with yes or no");
        answer = scanner.nextLine();
        if(answer.equals("yes")){
            Reservation();
        }else if(answer.equals("no")){
            Cancel();
        }
        else{
            throw new IllegalArgumentException("The answser should be either yes or no.");
        }
    }
    public void Cancel() {
        Airport airport = new Airport();
        Scanner scanner = new Scanner(System.in);
        System.out.println("What is yout seatNumber");
        int seatNo = scanner.nextInt();
        airport.RemovingPassenger(seatNo);
        if (p.getSeatNo().size() == 1) {
            p.getLofFlight().remove(0);

        } else if (p.getSeatNo().size() >= 1) {
            int index = p.getSeatNo().indexOf(seatNo);
            p.getLofFlight().remove(index);
        }
        System.out.println("Cancelling is complete.");
    }


    /*
    // Reserving a flight;
        // a for loop that would show the possible fligths
        Scanner scanner = new Scanner(System.in);
        System.out.println("How would you like us to search? By date or location");
        String answer = scanner.nextLine();
        if(answer.equals("location")){
            System.out.println("Where would you like to go?");
            String location = scanner.nextLine();
        }

        System.out.println("Where would you like to go?");
        String location = scanner.nextLine();
        Plane o=null;
        for (int index = 0; index < a.locations.length; index++) {
            if (a.locations[index].equals(location)) {
                o =a.objects[index];
                System.out.println(o);

            }
        }

      for(int index = 0; index < o.avaliableDates.length; index++){
           System.out.println( o.avaliableDates[index]);

       }
        System.out.println("Which date would you like to go?");
        String date = scanner.nextLine();
        int i=0;
        for (int index = 0; index < o.avaliableDates.length; index++) {
            if (o.avaliableDates[index].equals(date)) {
                i = index;

            }

     */




}








