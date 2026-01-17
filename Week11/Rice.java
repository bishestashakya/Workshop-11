package Week11;
public class Rice extends Crop implements Transportable
{
    Rice(double landArea)
    {
        super("Rice", "Monsoon", landArea);
    }
    
    @Override
    public double calculateYield()
    {
        return getLandArea() * 5.0;
    }

    @Override
    public double calculateWaterRequirement()
    {
        return getLandArea() * 1000;
    }
    
    @Override
    public double calculateTransportCost()
    {
        return getLandArea() * 500;
    }
    
    @Override
    public String getTransportMethod()
    {
        return "Transport Method: Tractor";
    }
}