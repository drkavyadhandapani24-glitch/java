import java.util.Scanner;
public class Main5{
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        int nm=sc.nextInt();
        if(nm>=35)
        {
            System.out.println("pass");
        }
        else
        {
            System.out.println("Fail");
        }
        sc.close();
    }
}

