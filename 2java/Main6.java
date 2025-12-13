//write a java program to  distribute candies equally among people
import java.util.Scanner;
public class Main6{
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        int c=sc.nextInt();
        int p=sc.nextInt();
        int eq=c/p;
        int remaining=c%p;
        System.out.println(eq);
        System.out.println(remaining);
    }
}

