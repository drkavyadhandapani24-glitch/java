//Write a java program to Pens Discount (Buy5,pay for3)Find Total Amount need to pay
import java.util.Scanner;
public class Main13{
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        Double pens=sc.nextDouble();
        Double amt=sc.nextDouble();
        Double rep=(pens/5)*3;
        Double tamt=(pens-rep)/amt;
        System.out.println("total amount:"+tamt);
        System.out.println("free pens:"+rep);
    }
}

