import java.util.Scanner;

/**
 * Write a description of class star here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class star
{
   public static void main(String[] args)
   {
       Scanner sc=new Scanner(System.in);
       System.out.println("enter the number");
       int n= sc.nextInt();
       for(int i=1;i<=n;i++)
       {
           System.out.printf("\n");
            for(int j=1;j<=n;j++)
            {
                System.out.print("*\t");
            }
       }
    }
}