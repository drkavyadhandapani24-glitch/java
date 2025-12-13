//Write a java program to print your roll number and name in the format:Roll no:123,Name:john
import java.util.Scanner;
public class Main18{
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
    int No=sc.nextInt();
    sc.nextLine();
    String Name=sc.nextLine();
    System.out.println("ROll no:"+No);
    System.out.println("Name:"+Name);
}
}