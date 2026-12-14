package medicare;
public class Room {
    private String id,type; private double dailyCharge; private boolean occupied;
    public Room(String id,String type,double charge){this.id=id;this.type=type;this.dailyCharge=charge;this.occupied=false;}
    public String getId(){return id;} public String getType(){return type;} public double getDailyCharge(){return dailyCharge;} public boolean isOccupied(){return occupied;} public void setOccupied(boolean value){occupied=value;}
    public String toString(){return id+" | "+type+" | ₹"+dailyCharge+"/day | "+(occupied?"Occupied":"Available");}
}
