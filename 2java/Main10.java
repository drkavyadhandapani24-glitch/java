//Write a java program to calculate selling price given cost price and profit
import java.util.Scanner;
public class Main10{
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        Double cp=sc.nextDouble();
        Double p=sc.nextDouble();
        Double sp=cp+p;
        System.out.println(sp);
    }
}

