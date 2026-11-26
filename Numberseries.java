
import java.math.BigInteger;

public class NumberSeries {

    // Method to display prime numbers between 0 and 500
    public static void primeNumbers() {

        System.out.println("Prime Numbers Between 0 and 500:");

        for (int num = 2; num <= 500; num++) {

            boolean isPrime = true;

            for (int i = 2; i <= Math.sqrt(num); i++) {

                if (num % i == 0) {
                    isPrime = false;
                    break;
                }
            }

            if (isPrime) {
                System.out.print(num + " ");
            }
        }

        System.out.println("\n");
    }

