//Write a java program to print your address in multiple line using\n.
import java.util.Scanner;
public class Main24{
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        String add=sc.nextLine();
        System.out.println(add.replace("","\n"));
    }
}
