import java.util.Scanner;
public class Main19{
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        int sp=sc.nextInt();
        if(sp>100)
        {
            System.out.println("over-speeding! Fine imposed.");
        }
        else{
            System.out.println("Speed iswithin limit.");
        }
    }
}