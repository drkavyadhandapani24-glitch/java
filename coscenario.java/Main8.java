import java.util.Scanner;
public class Main8{
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        int b=sc.nextInt();
        if(a<=b && a%100==0)
        {
            System.out.println("withdraw");
        }
        else{
            System.out.println(" can't withdraw");
        }
    }
}