import java.util.Scanner;
public class sendingParcels
{
    public static void main()
    {
        Scanner scanner=new Scanner(System.in);
        System.out.println("Enter parcel weight(in kg): ");
        double weight =scanner.nextDouble();
        double money;
        if(weight<=1.0)
        {
            money=15.0;
            System.out.println("Amount of money: "+ money);
        }
        else if(weight>1)
        {
            double extraWeight=weight-1.0;
            double units= extraWeight/0.500;
            money=15.0+ 8.0*units;
            System.out.println("Amount of money: "+ money);
        }
        else 
        {
            System.out.println("INVALID");
        }
        
    }
}