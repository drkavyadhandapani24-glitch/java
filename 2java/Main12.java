//write a java program to Maongoes Discount(Buy 3 Get 1Free)Find Total Amount need to pay 
import java.util.Scanner;
public class Main12{
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        Double mango=sc.nextDouble();
        Double amt=sc.nextDouble();
        Double rem=mango%4;
        Double totamt=(mango-rem)*amt;
        System.out.println("totalamount:"+totamt );
        System.out.println("free Mangoes:"+rem);
    }
}


