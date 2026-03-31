import java.util.Scanner;
public class Electricitybill 
{
    public static void main()
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Units consumed: ");
        int units=sc.nextInt();
        double totrate=0;
        if(units<=100)
        {
            totrate=units*0.8;
        }
        else if(units>100&&units<=300)
        {
            totrate=(units-100)*1+100*0.8;
        }
        else if(units>300)
        {
            totrate=(units-300)*2.5+100*0.8+200*1;
        }
        totrate=totrate+500;
        System.out.println("The bill is: "+totrate);
    }
}
