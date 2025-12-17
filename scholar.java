import java.util.Scanner;

/**
 * Write a description of class scholar here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class scholar
{
       public static void main(String args[])
    {
        Scanner sc=new Scanner (System.in);
        System.out.printf("enter the gpa (0.0 to 4.0)");
        float g = sc.nextFloat();
        System.out.printf("enter the attendence in percentage ");
        int a = sc.nextInt();
        System.out.printf("enter the attitude score(1-10)");
        int at=sc.nextInt();
        if(g>=3.2)
        {
            if(a>80)
            
            {
                if(at>5) System.out.printf("tHE STUDENT IS ELIGIBLE FOR A SCHOLARSHIP");
          else System.out.printf("tHE STUDENT IS  not ELIGIBLE FOR A SCHOlarship");

            }
            else System.out.printf("tHE STUDENT IS  not ELIGIBLE FOR A SCHOlarship");

        }
        else System.out.printf("tHE STUDENT IS  not ELIGIBLE FOR A SCHOlarship");
    }
    
}