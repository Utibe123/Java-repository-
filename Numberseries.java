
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

    // Method to display the first 100 Fibonacci numbers
    public static void fibonacci() {

        BigInteger first = BigInteger.ZERO;
        BigInteger second = BigInteger.ONE;

        System.out.println("First 100 Fibonacci Numbers:");

        for (int i = 1; i <= 100; i++) {

            System.out.print(first + " ");

            BigInteger next = first.add(second);

            first = second;
            second = next;
        }
    }

    // Main method
    public static void main(String[] args) {

        primeNumbers();

        fibonacci();
    }
}
