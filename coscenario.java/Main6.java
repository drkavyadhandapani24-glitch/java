import java.util.Scanner;
public class Main6{
        public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        int nm=sc.nextInt();
        int b=nm-100;
        if(b>100 &&b<=300)
        {
            System.out.println(b*5);
        }
        else if(b>300)
        {
            System.out.println(b*10);
        }
        else
        {
            System.out.println((b*10)+20);
        }
    }
        }