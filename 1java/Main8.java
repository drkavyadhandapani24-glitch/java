//Write a java program tp print the given hexadecimal  number in integer format
import java.util.Scanner;
    public class Main8
    {
public static void main(String[]args)
{
Scanner sc=new Scanner(System.in);
String a=sc.nextLine();
int nm=Integer.parseInt(a,16);
System.out.printf("%d",nm);
}
    }