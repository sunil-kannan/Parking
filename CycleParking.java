import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

enum VechicleType{
    CYCLE
}
abstract class Vehicle{
    boolean isOperational = true;
    VechicleType vehicleType;

    public Vehicle(VechicleType vehicleType) {
        this.vehicleType = vehicleType;
    }
}
class ParkingSlot extends Vehicle{
    int rowPosition;
    int columnPosition;
    boolean isSlotAvailable = true;
    public ParkingSlot( int rowPosition, int columnPosition, VechicleType vehicleType) {
        super(vehicleType);
        this.rowPosition = rowPosition;
        this.columnPosition = columnPosition;
    }


}

abstract class Parking{

    long totalCapacity;
    long availableSlotCount;
    int vehiclePerRow;
    int numberOfRows;
    String name;
    long totalSqFt;
    Map<String, ParkingSlot> parkingSlots = new HashMap<>();

    public Parking( int vehiclePerRow, int numberOfRows, String name, long totalSqFt) {
        this.vehiclePerRow = vehiclePerRow;
        this.numberOfRows = numberOfRows;
        this.name = name;
        this.totalSqFt = totalSqFt;
        this.totalCapacity = (long) this.vehiclePerRow * this.numberOfRows;
        this.availableSlotCount = this.totalCapacity;

        this.initializeSlot();
    }

    public void initializeSlot(){
        for(int i=0; i<numberOfRows; i++){
            for(int j=0; j<vehiclePerRow; j++){
                ParkingSlot parkingSlot = new ParkingSlot( i, j, VechicleType.CYCLE );
                String key = String.format("%d%d", i, j);
                parkingSlots.put(key , parkingSlot);
            }
        }
    }

    public long getAvailableSlotCount(){
        return this.availableSlotCount;
    }

    public synchronized void parkVehicle(String ticketNumber){
        ParkingSlot parkingSlot = parkingSlots.get(ticketNumber);
        if(parkingSlot.isSlotAvailable){
            parkingSlot.isSlotAvailable = false;
        }
        this.availableSlotCount--;
    }

    public synchronized void releaseVehicle(String ticketNumber){
        ParkingSlot parkingSlot = parkingSlots.get(ticketNumber);
        if(!parkingSlot.isSlotAvailable && parkingSlot.isOperational){
            parkingSlot.isSlotAvailable = true;
        }else{
            throw new UnsupportedOperationException("Parking slot is not available or the cycle is not in operational");
        }
        this.availableSlotCount++;
    }

    public void showAvailabilityForParking(){
        for(Map)
    }

    public List<String> showAvailabilityOfVehicle(){
        List<String> availability = new ArrayList<>();
        for(Map.Entry<String, ParkingSlot> slot : parkingSlots.entrySet()){
            ParkingSlot parkingSlot = slot.getValue();
            if(!parkingSlot.isSlotAvailable && parkingSlot.isOperational){
                availability.add(slot.getKey());
            }
        }
        return availability;
    }

    public String nearestAvailableParkingSlot(){
        for(Map.Entry<String, ParkingSlot> slot : parkingSlots.entrySet()){
            ParkingSlot parkingSlot = slot.getValue();
            if(!parkingSlot.isSlotAvailable && parkingSlot.isOperational){
                availability.add(slot.getKey());
            }
        }
    }

    public boolean checkAvail(String ticketNumber){
        String ti = matrix.get(ticketNumber);
        if(mat[Integer.parseInt(ti.charAt(0)+"")][Integer.parseInt(ti.charAt(1)+"")] == 0) return true;
        else return false;
    }
    public void printBill(String ticketNumber){
        String ti = matrix.get(ticketNumber);
        int time = ((int) (Math.random()*10));
        System.out.println("Your Duration= " + time + "hrs");
        int bill = time * 100;
        System.out.println("Your bill = " + bill+"/-");
    }
    public void showStatus(){
        for(int i =0; i < mat.length; i++){
            for(int j =0; j < mat[i].length; j++){
                System.out.print(mat[i][j]+ " ");
            }
            System.out.println();
        }
    }

}





public class CycleParking extends Parking {

    public CycleParking(  int cyclesPerRow, int numberOfRows, long totalSqFt, String name) {
        super( cyclesPerRow, numberOfRows, name, totalSqFt);
    }





    public static void main(String[] args) {
        CycleParking cycleParking = new CycleParking(01, 3, 2, 900, "Cycle Parking Lot - A Block");

    }

}
