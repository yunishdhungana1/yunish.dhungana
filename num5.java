import java.util.Scanner;

/**
 * Write a description of class num5 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class num5
{
    public static void main(String args[])
    {
        Scanner sc=new Scanner (System.in);
        System.out.printf("enter the number");
        int n = sc.nextInt();
        if(n%3==0)
        {
            if(n%5==0)
            System.out.printf("the num is divisible by 3 and 5");
        }
        else 
        System.out.printf("the num is not divisible by 3 and 5");
    }
}