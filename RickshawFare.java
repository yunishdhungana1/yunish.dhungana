import java.util.Scanner;

public class RickshawFare {
    public static void main(String[] args) {
        
        final double BASE_FARE = 25.0;
        final double PER_KM = 12.0;
        final double PER_MINUTE = 2.0;
        final double LOCAL_DISCOUNT = 0.10; // 10% discount
        final double NIGHT_SURCHARGE = 0.15; // 15% surcharge
        Scanner scan = new Scanner(System.in);
        System.out.print("Enter distance (in km): ");
        double distance = scan.nextDouble();
        System.out.print("Enter time (in minutes): ");
        double time = scan.nextDouble();

        
    }
}
