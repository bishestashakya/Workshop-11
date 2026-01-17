package Week11;
public abstract class Delivery
{
    private int orderId;
    private double distanceInKm;
    private String pickupLocation;
    private String dropOffLocation;
    
    public Delivery(int id, double distanceInKm, String pickupLocation, String dropOffLocation)
    {
        this.orderId=orderId;
        this.distanceInKm=distanceInKm;
        this.pickupLocation=pickupLocation;
        this.dropOffLocation=dropOffLocation;
    }
    
    public double getDistance()
    {
        return this.distanceInKm;
    }
    
    public abstract double calculateCharge();
    public abstract double estimateTime();
}