import java.util.Scanner;
public class Main4{
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        int nm=sc.nextInt();
        if(nm>=100)
        {
            System.out.println("Fever");
        }
        else
        {
            System.out.println("body temperature");
        }
        sc.close();
    }
        }