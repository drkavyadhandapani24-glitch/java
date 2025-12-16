import java.util.Scanner;
public class Main9{
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        String a=sc.nextLine();
        if(a.equals("red"))
        {
            System.out.println("Stop");
        }
        else if(a.equals("yellow"))
        {
            System.out.println("Ready");
        }
        else{
            System.out.println("Go");
        }
    }
}
