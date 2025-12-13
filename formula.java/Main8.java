//Write a java program to find the perimeter of a rectangle
import java.util.Scanner;
public class Main8{
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        Double l=sc.nextDouble();
        Double b=sc.nextDouble();
        Double p=2*(l+b);
        System.out.println(p);
    }
}