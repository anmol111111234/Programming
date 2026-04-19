import java.util.Scanner;
import java.time.LocalTime;

public class RickshawFare {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Distance (in km): ");
        double distance = sc.nextDouble();
        System.out.println("Enter Time (in minutes): ");
        double minutes = sc.nextDouble();
        LocalTime now = LocalTime.now();
        int hour = now.getHour();
        boolean isNight;
        if (hour >= 20 || hour < 6) {
            isNight = true;
        } else {
            isNight = false;
        }
        double baseFare = 50.0;
        double ratePerKm = 40.0;
        double totalFare = baseFare + (distance * ratePerKm);
        if (isNight) {
            totalFare = totalFare * 1.5;
        }
    }
}