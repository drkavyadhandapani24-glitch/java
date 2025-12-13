//Write a java program to convert Fahrenheit to celsius
import java.util.Scanner;
public class Main5{
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        Double f=sc.nextDouble();
        Double c=0.5*(f-32);
        System.out.println(c);
    }
}
