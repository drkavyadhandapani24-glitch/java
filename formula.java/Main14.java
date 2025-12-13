//Write a java program to find surface area and surface of a cylinder
import java.util.Scanner;
public class Main14{
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        Double r=sc.nextDouble();
        Double h=sc.nextDouble();
        Double s=(2*3*14*r)*(r+h);
        Double v=3.14*(r*r)*h;
        System.out.println(s);
        System.out.println(v);
    }
}
