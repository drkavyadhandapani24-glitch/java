import java.util.Scanner;
public class Main19{
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        char ch=sc.next().charAt(0);
        int as=(int)ch;
        if(as%2==0)
        System.out.println("even number");
        else
        System.out.println("odd number");
    }
}