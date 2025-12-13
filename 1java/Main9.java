//Write a java program to print the given octal number in integer format 
import java.util.Scanner;
    public class Main9
    {
public static void main(String[]args)
{
Scanner sc=new Scanner(System.in);
String a=sc.nextLine();
int nm=Integer.parseInt(a,8);
System.out.printf("%d",nm);
}
    }
