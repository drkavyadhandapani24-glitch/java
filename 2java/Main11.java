//Write a java program to calculate cost price given selling price and loss
import java.util.Scanner;
public class Main11{
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        Double sp=sc.nextDouble();
        Double l=sc.nextDouble();
        Double cp=sp-l;
        System.out.println(cp);
    }
}
