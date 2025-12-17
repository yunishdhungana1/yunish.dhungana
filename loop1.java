/**
 * Write a description of class loop1 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class loop1
{
    public static void main(String args[])
    {
        for(int i=1;i<=10;i++)
        {
            System.out.print((i*2) + " ");
        }
      
          System.out.println();
          int i=1;
          while(i<=10)
          {
            System.out.print((i*2) + " ");
            i++;
          }
          System.out.println();
          int j=1;
          do{
              System.out.print((j*2) + " ");
              j++;
          }while(j<=10);
          
    }
}