package Week11;
public abstract class Crop
{
    private String cropName;
    private String season;
    private double landArea;
    
    public Crop(String cropName, String season, double landArea)
    {
        this.cropName=cropName;
        this.season=season;
        this.landArea=landArea;
    }
    
    public void setLandArea(double landArea)
    {
        this.landArea=landArea;
    }
    
    public double getLandArea()
    {
        return this.landArea;
    }
        
    public abstract double calculateYield();
    public abstract double calculateWaterRequirement();
    
    public void displayCropInfo()
    {
        System.out.println("Details of Crop:");
        System.out.println("Crop Name:" + cropName);
        System.out.println("Season:" + season);
        System.out.println("Land Area:" + landArea);
        System.out.println("Expected Yield:" + calculateYield());
        System.out.println("Water Requirement:" + calculateWaterRequirement());
    }
}