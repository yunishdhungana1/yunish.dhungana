
/**
 * Write a description of class array here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class array
{
    public static void main(String [] args)
    {
        int a[][]={{2,3,4,5,6,7,8,9},{2,5,6,8,34,66},{35,443,564,2344}};
        for(int i=0;i<a.length;i++)
        {
            for(int j=0;j<a[i].length;j++)
            {
                System.out.println(a[i][j]);
            }
        }
        
    }
}