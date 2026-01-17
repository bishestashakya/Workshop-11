package Week11;
public class CropManagementApp
{
    public static void main(String[] args)
    {
        Rice c1= new Rice(3.0);
        c1.displayCropInfo();
        c1.getTransportMethod();
        
        System.out.println();
        
        Wheat c2= new Wheat(2.0);
        c2.displayCropInfo();
        c1.getTransportMethod();
        System.out.println();
        
        Maize c3= new Maize(1.0);
        c3.displayCropInfo();
        c1.getTransportMethod();
    }
}