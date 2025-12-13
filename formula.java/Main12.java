//Write a java program to find area and volume of a cuboid
import java.util.Scanner;
public class Main12{
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        Double l=sc.nextDouble();
        Double b=sc.nextDouble();
        Double h=sc.nextDouble();
        Double s=2*((l*b)+(b*h)+(h*l));
        Double v=l*b*h;
        System.out.println(s);
        System.out.println(v);
    }
}

        