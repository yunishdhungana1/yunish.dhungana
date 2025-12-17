import java.util.Scanner;

/**
 * Write a description of class passfail here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class passfail
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner( System.in);
        System.out.printf("enter the percentage of student");
        int n=sc.nextInt();
        if(n>=0 && n<=100)
        {
        if(n>=40) System.out.printf("the student has passed and his % ="+n);
        else System.out.printf("the student has failed");
        
    }
        
        
    }
}