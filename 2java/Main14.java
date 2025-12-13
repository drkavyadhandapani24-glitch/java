//Write a java program to currency note from Atm
import java.util.Scanner;
public class Main14{
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        Double currencynotes=sc.nextDouble();
        Double Atm=sc.nextDouble();
        Double amt=sc.nextDouble();
        Double a=amt/200;
        Double b=amt/500;
        Double c=amt/1000;
        System.out.println("200 Notes:"+a);
        System.out.println("500 Notes:"+b);
        System.out.println("1000 Notes:"+c);
    }
}
