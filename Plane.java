public class Plane {
    private int planeN;
    private String planeT;
    private String startingP;
    private String endingP;


    public Plane(String planeT,int planeN,String startingP, String endingP){
        this.planeT=planeT;
        this.planeN=planeN;
        this.startingP=startingP;
        this.endingP=endingP;

    }

    public void setPlaneT(String planeT) {this.planeT = planeT;}

    public void setPlaneN(int planeN) {this.planeN = planeN;}

    public void setEndingP(String endingP) {
        this.endingP = endingP;
    }

    public void setStartingP(String startingP) {
        this.startingP = startingP;
    }

    public String getEndingP() {
        return endingP;
    }

    public String getStartingP() {
        return startingP;
    }

    public int getPlaneN() {return planeN;}

    public String getPlaneT() {return planeT;}


}
