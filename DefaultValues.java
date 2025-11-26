public class DefaultValues
{
    byte b;
    short s;
    int i;
    long l;
    float f;
    double d;
    char c;
    boolean bo;
     public static void main(String[] args)
    {
        DefaultValues obj = new DefaultValues();

        
        System.out.println("Default byte value: " + obj.b);
        System.out.println("Default short value: " + obj.s);
        System.out.println("Default int value: " + obj.i);
        System.out.println("Default long value: " + obj.l);
        System.out.println("Default float value: " + obj.f);
        System.out.println("Default double value: " + obj.d);
        System.out.println("Default char value: '" + obj.c + "'"); 
        System.out.println("Default boolean value: " + obj.bo);
        // Default values are only assigned to member variables (fields) of a class outside main.
        // Local variables declared inside a method do NOT get default values.
        // If you try to use a local variable without initializing it, the compiler
        // will throw an error because Java requires all local variables to be
        // explicitly initialized before use.
    }
}
