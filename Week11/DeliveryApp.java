package Week11;
public class DeliveryApp
{
    public static void main(String[] args)
    {
        Notifications d1= new CarDelivery(1001, 10, "Chabahil", "Thankot");
        d1.notify("Your order has been placed."); //dynamic method dispatch
    }
}