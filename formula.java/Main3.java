//Write a java program to find  the area of a circle
import java.util.Scanner;
public class Main3{
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        int r=sc.nextInt();
        Double area=3.14*(r*r);
        System.out.println("area:"+area);
    }
}
