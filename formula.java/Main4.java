//Write a java Program to find tha distance between two points
import java.util.Scanner;
public class Main4{
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        Double x1=sc.nextDouble();
        Double x2=sc.nextDouble();
        Double y1=sc.nextDouble();
        Double y2=sc.nextDouble();
        double dis=Math.sqrt(Math.pow((x2-x1),2)+Math.pow((y2-y1),2));
        System.out.println(dis);
    }
}
