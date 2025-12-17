
/**
 * Write a description of class loop3 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class loop3
{
    public static void main(String args[])
    {
        int i=0;
        int j=1;
          do{
              i=i+(j*j);
              
              j++;
          }while(j<=10);
         
              System.out.print(i);
           
    }
}