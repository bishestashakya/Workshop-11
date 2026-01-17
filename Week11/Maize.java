package Week11;
public class Maize extends Crop implements Transportable
{
    Maize(double landArea)
    {
        super("Maize", "Hill-friendly", landArea);
    }
    
    @Override
    public double calculateYield()
    {
        return getLandArea() * 3.0;
    }

    @Override
    public double calculateWaterRequirement()
    {
        return getLandArea() * 300;
    }
    
    @Override
    public double calculateTransportCost()
    {
        return getLandArea() * 300;
    }
    
    @Override
    public String getTransportMethod()
    {
        return "Transport Method: Pickup Trucks";
    }
}