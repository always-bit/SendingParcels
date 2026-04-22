import java.util.Scanner;
public class prosaicnum 
{
    public static void main()
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a number: ");
        int num=sc.nextInt();
        Boolean isprosaic=true;
        for(int i=0;i*(i+1)<=num;i++)
        {
            if(i*(i+1)==num)
            {
                isprosaic=true;
            }
            else 
            {
                isprosaic=false;
            }
        }
       if(isprosaic=true)
       {
        System.out.println("PROSAIC NUMBER");
       }
       else 
       {
        System.out.println("NOT A PROSAIC NUMBER");
       }
    }
}
