import java.util.Random;
public class Flight {
    private String[][] seat;
    private int flightNo;
    private int gateNumber;
    private String date;
    private Plane p;

    public Flight(Plane p,String date){
        Random r= new Random();
        this.p=p;
        if(p.getPlaneT().equals("S")) {
            seat = new String[2][10];// how to do it with it types of planes;
        }else if(p.getPlaneT().equals("M")) {
            seat = new String[3][10];
        }else if (p.getPlaneT().equals("L")) {
            seat = new String[4][10];
        }


        flightNo=r.nextInt(100);
        gateNumber=r.nextInt(100);
        this.date=date;

    }

    public void setDate(String date) {this.date = date;}

    public String getDate() {return date;}

    public int getGateNumber() {return gateNumber;}

    public int getFlightNo() {return flightNo;}

    public Plane getP() {
        return p;
    }

    public String[][] getSeat() {
        return seat;
    }
    public int getSeatLenght(){
        return seat.length;
    }
    public Boolean isOccupied(int row , int coloumn){
        for (int i=0;i<seat.length;i++){
            for(int j=0;j<seat[i].length;j++){
                if(row==i&&coloumn==j&&seat[i][j].equals("O")){
                    return true;
                }
            }
        }
        return false;
    }

    public Boolean isFull(){
        int count = 0;
        for (int i=0;i<seat.length;i++){
            for(int j=0;j<seat[i].length;j++){
                seat[i][j]="";
                if(seat[i][j].equals("O")){
                    count++;

                }
            }
        }
        if(count== seat.length){
            return false;
        }
        return true;
    }

    public void add(int row ,int coloumn){
        for (int i=0;i<seat.length;i++){
            for(int j=0;j<seat[i].length;j++){
                if(row==i&&coloumn==j&&!seat[i][j].equals("O")){
                    seat[i][j]="O";
                }
            }
        }

    }


}
