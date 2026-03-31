import java.util.Scanner;
public class threeNegativeOrPositive
{
    public static void main()
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter first number: ");
        int num1=sc.nextInt();
        System.out.println("Enter second number: ");
        int num2=sc.nextInt();
        System.out.println("Enter third number: ");
        int num3=sc.nextInt();
        if(num1==num2&&num2==num3)
        {
            System.out.println("The numbers are equal.");
        }
        else if(num1>num2&&num1>num3)
        {
            System.out.println("The greatest number is "+num1);
        }
        else if(num2>num1&&num2>num3)
        {
            System.out.println("The greatest number is "+num2);
        }
        else if(num3>num2&&num3>num1)
        {
            System.out.println("The greatest number is "+num3);
        }
        if(num1>0&&num2>0&&num3>0)
        {
            System.out.println("All positive");
        }
        else if(num1<0&&num2<0&&num3<0)
        {
            System.out.println("All negative");
        }
        else
        {
            System.out.println("Mixed numbers");
        }

    }
}