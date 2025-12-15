import java.util.Scanner;
public class Main16{
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        int b=sc.nextInt();
        int las=a % 10;
        int last=b % 10;
        if(las==last)
        System.out.println("equal");
        else
        System.out.println("is not equal");
    }
}