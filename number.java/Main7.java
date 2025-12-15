import java.util.Scanner;
public class Main7{
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        int dig=a%10;
        if(dig%3==0)
        System.out.println(a+"is divisible by 3");
        else
        System.out.println(a+"is not divisible by 3");
    }
}