//Write a java program to find the area of a triangle
import java.util.Scanner;
public class Main2{
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        int b=sc.nextInt();
        int h=sc.nextInt();
        Double area=0.5*b*h;
        System.out.println("area:"+area);
    }
}
