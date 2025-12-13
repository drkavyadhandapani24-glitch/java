//Write a java program to convert celsius to Fahrenheit.
import java.util.Scanner;
public class Main6{
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        Double c=sc.nextDouble();
        Double f=(1.8*c)+32;
        System.out.println(f);
    }
}

