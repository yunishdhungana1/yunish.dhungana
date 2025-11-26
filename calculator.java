import java.util.Scanner;

/**
 * Write a description of class calculator here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class calculator
{
    public static void main(String args[]){
        Scanner scan = new Scanner(System.in);
        
        System.out.println("enter the first number you desired:");
        int num1=scan.nextInt();
        
        System.out.println("enter the second num you desired:");
        int num2=scan.nextInt();
        System.out.println("the first num you entered is "+num1);
         System.out.println("the second num you entered is "+num2);
        //System.out.println("enter the number your name ");
        //String name =scan.nextLine();
        //scan.nextLine(); 
        // it clears buffer
        //System.out.println("your name is:" +name);
    }
}