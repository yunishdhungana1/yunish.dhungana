import java.util.Scanner;

/**
 * Write a description of class gpa here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class gpa
{
   public static void main(String args[])
    {
        Scanner sc=new Scanner (System.in);
        System.out.printf("enter the gpa (0.0 to 4.0)");
        float n = sc.nextFloat();
        if(n>=0.0 && n<=4.0)
        {
             if(n>=3.6 && n<=4.0) System.out.printf("the student gets A+");
             
              else if(n>=3.2 && n<=3.6) System.out.printf("the student gets A");
       else if(n>=2.8 && n<=3.2) System.out.printf("the student gets B+");
      else if(n>=2.4 && n<=2.8) System.out.printf("the student gets A");    
       else if(n>=2.0 && n<=2.4) System.out.printf("the student gets C+");
       else if(n>=1.6 && n<=2.0) System.out.printf("the student gets C");
        
        else System.out.printf("the student has failed");
       
       
       
    }
    }
    
}