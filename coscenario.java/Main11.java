import java.util.Scanner;
public class Main11{
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        if(n<15)
        {
            System.out.println("Cold");
        }
        else if(n>15 && n<25)
        {
            System.out.println("pleasant");
        }
        else if(n>25 && n<35)
        {
            System.out.println("hot");
        }
        else{
            System.out.println("hotwave");
        }

    }
}