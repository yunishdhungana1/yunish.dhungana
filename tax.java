import java.util.Scanner;

/**
 * Write a description of class tax here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class tax
{
   
       public static void main(String args[])
    {
        Scanner sc=new Scanner (System.in);
        System.out.printf("enter the annual income(NPR)");
        Double a = sc.nextDouble();
        Double b=0.0;
       Double c=0.0;
       Double d=0.0;
        if (a>0 && a<=500000)
        {
          b=a*0.01;
          System.out.printf("YOUR TAX AMMOUNT IS: "+b);
        }
        else if (a>=500001 && a<=700000)
        {
          
          b=(a-500000)* 0.10;
          c=(500000*0.01)+ b;
          System.out.printf("YOUR TAX AMMOUNT IS: "+c);
        }
        else if (a>=700001 && a<=1000000)
        {
          
          b=(500000*0.01)+(200000* 0.10);
          c=(a-700000)* 0.20;
          d=b+c;
          System.out.printf("YOUR TAX AMMOUNT IS: "+d);
        }
        else if (a>=1000001 && a<=2000000)
        {
          
          b=(500000*0.01)+(200000* 0.10)+(300000*0.20);
          c=(a-1000000)* 0.30;
          d=b+c;
          System.out.printf("YOUR TAX AMMOUNT IS: "+d);
        }
        else if (a>=2000001 && a<=5000000)
        {
          
          b=(500000*0.01)+(200000* 0.10)+(300000*0.20)+(1000000*0.30);
          c=(a-2000000)* 0.36;
          d=b+c;
          System.out.printf("YOUR TAX AMMOUNT IS: "+d);
        }
        else if (a>=5000001)
        {
          
          b=(500000*0.01)+(200000* 0.10)+(300000*0.20)+(1000000*0.30)+(3000000*0.36);
          c=(a-5000000)* 0.39;
          d=b+c;
          System.out.printf("YOUR TAX AMMOUNT IS: "+d);
        }
        else{
          System.out.printf("error");  
        }
    
    }
    
}