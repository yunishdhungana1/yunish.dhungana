
/**
 * Write a description of class qn6 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class qn6
{
   public static void main(String[] args){
       int waterlevel = 950;
       System.out.println("the water level is:" +waterlevel);
       //if/else
       // ? :
       //String message = (waterlevel > 1000)
       //?"warning!!!!"
       //:"normal";
       //System.out.println(message);
       if(waterlevel>1000){
           System.out.println("warning");
       }else{
           System.out.println("normal");
       }
   }
}