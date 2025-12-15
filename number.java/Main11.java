import java.util.Scanner;
public class Main11{
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        int first=a%10;
        if(first%2==0)
        System.out.println(a+"is even");
        else
        System.out.println(a+"is odd");
    }
}