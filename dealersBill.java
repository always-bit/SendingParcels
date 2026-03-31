import java.util.Scanner;
public class dealersBill 
{
    public static void main(String[] args) 
    {
        Scanner sc=new Scanner(System.in);
        double totalaftertax=0;

        System.out.println("Enter date of purchase: ");
        String date=sc.next();

        System.out.println("Enter name of buyer: ");
        String name=sc.next();

        System.out.println("Enter price of Cricket bats: ");
        double pricecricketbat=sc.nextDouble();

        System.out.println("Enter price of Balls in boxes: ");
        double priceballsinboxes=sc.nextDouble();

        System.out.println("Enter price of Gloves: ");
        double pricegloves=sc.nextDouble();

        System.out.println("Enter quantity of Cricket bats: ");
        int qtycricketbat=sc.nextInt();

        System.out.println("Enter quantity of Balls in boxes: ");
        int qtyballsinboxes=sc.nextInt();

        System.out.println("Enter quantity of Gloves: ");
        int qtygloves=sc.nextInt();

        double totalcricketbat=pricecricketbat*qtycricketbat;

        double totalballsinboxes=priceballsinboxes*qtyballsinboxes;

        double totalgloves=pricegloves*qtygloves;

        double totalamt= totalcricketbat+totalballsinboxes+totalgloves;

        if(totalamt>1500.0)
        {
           totalaftertax =totalamt + totalamt*15/100.0;
        }
        else if(totalamt>1000)
        {
            totalaftertax =totalamt + totalamt*10/100.0;
        }
        else 
        {
            totalaftertax =totalamt + totalamt*5/100.0;
        }
        System.out.println("\nS.No.\tItem\t        Price\tQuatity\t   Amount");

        System.out.println("\n1.\tCricket Bat\t"+pricecricketbat+"\t"+qtycricketbat+"\t"+"   "+totalcricketbat);

        System.out.println("\n2.\tBalls in Boxes\t"+priceballsinboxes+"\t"+qtyballsinboxes+"\t"+"   "+totalballsinboxes);

        System.out.println("\n3.\tGloves\t"+"        "+pricegloves+"\t"+qtygloves+"\t"+"   "+totalgloves);
        
        System.out.println("Total amount after tax: "+totalaftertax);
    }
}
