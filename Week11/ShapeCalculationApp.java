package Week11;
public class ShapeCalculationApp
{
    public static void main(String[] args)
    {
        Shape[] s=new Shape[2];
        
        s[0]=new Rectangle(12, 6); //objects through array
        System.out.println("For Rectangle");
        s[0].displayShapeInfo();
        System.out.println();
        
        s[1]=new Circle(5);
        System.out.println("For Circle");
        s[1].displayShapeInfo();
    }
}