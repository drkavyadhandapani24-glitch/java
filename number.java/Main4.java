import java.util.Scanner;
public class Main4{
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        if(a>=100&&a<=999)
        System.out.println(a+"is a 3-digit number");
        else
        System.out.println(a+"is not a 3-digit number");
    }
}