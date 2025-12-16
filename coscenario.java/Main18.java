import java.util.Scanner;
public class Main18{
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        if(n<=20)
        {
            System.out.println("low Data");
        }
        else if(n>20 && n<=50)
        {
            System.out.println("Half consumed");
        }
        else {
            System.out.println("Data over");
        }
    }
}