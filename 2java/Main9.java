//Write a java program to calculate salary of employee
import java.util.Scanner;
public class Main9{
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        Double p=sc.nextDouble();
        Double pf=0.08*p;
        Double insu=0.05*p;
        Double sal=p-(pf+insu);
        System.out.println(sal);
    }
}

