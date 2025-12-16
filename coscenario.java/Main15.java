import java.util.Scanner;
public class Main15{
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        long  sp=sc.nextLong();
        if(sp> 0000000000l && sp< 9999999999l)
        {
            System.out.println("Valid Number");
        }
        else{
            System.out.println("Invalid Number");
        }
    }
}