//Write a java program to calculate Simple Interest 
//p-principle,t-time,r-rate
import java.util.Scanner;
public class Main8{
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        int p=sc.nextInt();
        int t=sc.nextInt();
        int r=sc.nextInt();
        int si=p*t*r/100;
        System.out.println(si);
    }
}



