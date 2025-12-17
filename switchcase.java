import java.util.Scanner;

/**
 * Write a description of class switchcase here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class switchcase
{
    public static void main (String args[])
    {
       Scanner sc = new Scanner(System.in);
       System.out.printf("enter the mp");
       float mp = sc.nextFloat();
       System.out.printf("enter the categories A,B,C,D");
       char q = sc.next().charAt(0);
       double sp=0;
       switch(q){
           case 'A':
               sp= mp-(mp*0.6);
            System.out.printf("the price after discount is "+sp);
            break;
            
            case 'B':
               sp= mp-(mp*0.4);
            System.out.printf("the price after discount is "+sp);
            break;
            
            case 'c':
               sp= mp-(mp*0.2);
            System.out.printf("the price after discount is "+sp);
            break;
            
            case 'D':
               sp= mp-(mp*0.1);
            System.out.printf("the price after discount is "+sp);
            break;
            
             default:
                 System.out.printf("Enter valid category ");
                 
             
               
       }
    }
}