public class Vehicle {
    private int vehicleId;
    private VehicleType vt;
    private Vehiclestatus vs;
    private double rentalCost;

    public Vehicle(int vd,VehicleType vt,Vehiclestatus vs,double r)
    {
        this.vehicleId=vd;
        this.vt=vt;
        this.vs=vs;
        this.rentalCost=r;
    }

    public int getVehicleId() {
        return vehicleId;
    }
}
