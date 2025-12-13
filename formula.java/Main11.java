//Write a java program to find surface area,volume,and perimeter of cube
import java.util.Scanner;
public class Main11{
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        Double a=sc.nextDouble();
        Double s=6*(a*a);
        Double v=Math.pow(a,3);
        Double p=12*a;
        System.out.println(s);
        System.out.println(v);
        System.out.println(p);
    }
}
