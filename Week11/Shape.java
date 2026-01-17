package Week11;
public abstract class Shape implements Drawable
{
    public abstract double calculateArea();
    public abstract double calculatePerimeter();
    
    public void displayShapeInfo()
    {
        System.out.println("Area of the given shape:" + calculateArea());
        System.out.println("Perimeter of the given shape:" + calculatePerimeter());
    }
} 