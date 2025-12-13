//Write a java program to find surface area and volume of a sphere
import java.util.Scanner;
public class Main13{
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        Double r=sc.nextDouble();
        Double s=4*3.14*(r*r);
        Double v=0.8*3.14*(Math.pow(4,3));
        System.out.println(s);
        System.out.println(v);
    }
}