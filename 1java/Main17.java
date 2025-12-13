//Write a java program to print your date of birth in the format dd/mm/yyyy
import java.util.Scanner;
public class Main17{
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        int b=sc.nextInt();
        int c=sc.nextInt();
        System.out.println(a+"/"+b+"/"+c);
        sc.close();
    }
}
