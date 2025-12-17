
/**
 * Write a description of class abc here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class abc
{
    //instance variable
    int student_id;
    String student_name;
     
    public void display()
    {
        student_id=1;
        student_name="samir";
        System.out.println("id: " +student_id);
         System.out.println("name: " +student_name);
    }
    public static void main(String[] args)
    {
        abc obj = new abc();
        obj.display();
    }
    
    }
    
