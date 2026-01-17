package Week11;
public class Wheat extends Crop implements Transportable
{
    Wheat(double landArea)
    {
        super("Wheat", "Winter",  landArea);
    }
    
    @Override
    public double calculateYield()
    {
        return getLandArea() * 4.0;
    }

    @Override
    public double calculateWaterRequirement()
    {
        return getLandArea() * 600;
    }
    
    @Override
    public double calculateTransportCost()
    {
        return getLandArea() * 400;
    }
    
    @Override
    public String getTransportMethod()
    {
        return "Transport Method: Tractor";
    }
}