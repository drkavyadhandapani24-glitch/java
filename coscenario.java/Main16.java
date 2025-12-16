import java.util.Scanner;
public class Main16{
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        int sp=sc.nextInt();
        if(sp>=1 && sp<=5)
        {
            System.out.println("Weekday: "+150);
        }
        else{
            System.out.println("Weekend: "+250);
        }
    }
}