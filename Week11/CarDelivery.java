package Week11;
public class CarDelivery extends Delivery implements Notifications
{
    public static final double per_km_charge=40;
    public static final double min_per_charge=5;
    
    public CarDelivery(int id, double distanceInKm, String pickupLocation, String dropOffLocation)
    {
        super(id, distanceInKm, pickupLocation, dropOffLocation);
        
    }
    
    @Override
    public double calculateCharge()
    {
        return super.getDistance() * per_km_charge;
    }
    
    @Override
    public double estimateTime()
    {
        return super.getDistance() * min_per_charge;
    }
    
    @Override
    public void notify(String message)
    {
        System.out.println(message);
    } 
    
    public double display()
    {
        return this.calculateCharge();
    }
}