import java.util.Scanner;

/**
 * Write a description of class sellingprice here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class sellingprice
{
    public static void main(String args[])
    {
        Scanner sc=new Scanner (System.in);
        System.out.printf("enter the mp");
        float mp= sc.nextFloat();
        System.out.printf("enter the categories (a,b,c,d)");
        char a = sc.next().charAt(0);
        double sp=0;
        if(a=='A')
        {
            sp= mp-(mp*0.6);
            System.out.printf("the price after discount is "+sp);
            
        }
        else if(a=='B')
        {
            sp= mp-(mp*0.4);
            System.out.printf("the price after discount is "+sp);
            
        }
        else if(a=='C')
        {
            sp= mp-(mp*0.2);
            System.out.printf("the price after discount is "+sp);
            
        }
        else if(a=='D')
        {
            sp= mp-(mp*0.1);
            System.out.printf("the price after discount is "+sp);
            
        }
        else System.out.printf("you need to choose from A,B,C,D");
        
        
    }
    
}