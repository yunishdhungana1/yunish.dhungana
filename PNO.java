import java.util.Scanner;
/**
 * Write a description of class PNO here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class PNO
{
    
    public static void main(String args[])
    {
        Scanner sc=new Scanner (System.in);
        System.out.printf("enter the number");
        int n = sc.nextInt();
        if (n>0) System.out.printf("the num is positive"+n);
        else if (n<0) System.out.printf("the num is negative"+n);
        else System.out.printf("the num is zero"+n);
    }
}