import java.util.Scanner;
public class Main14{
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        int sp=sc.nextInt();
        if(sp>100)
        {
            System.out.println("speed exceeds 100");
        }
        else{
            System.out.println("speed  not exceeds 100");
        }
    }
}