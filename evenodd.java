import java.util.Scanner;

/**
 * Write a description of class evenodd here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class evenodd
{
    public static void main(String args[])
    {
        Scanner sc=new Scanner (System.in);
        System.out.printf("enter the number");
        int n = sc.nextInt();
        if(n>0)
        {
        if(n%2==0) System.out.printf("the num is even");
        else System.out.printf("the num is odd");
    }
    else System.out.printf("the number is negative");
    }
}