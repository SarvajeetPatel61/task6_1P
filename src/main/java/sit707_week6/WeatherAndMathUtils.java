package sit707_week6;

/**
 * Utility class for weather advice and math functions.
 */
public class WeatherAndMathUtils {

    // Thresholds
    public static final double DANGEROUS_WINDSPEED  = 70.0;
    public static final double DANGEROUS_RAINFALL   = 6.0;
    public static final double CONCERNING_WINDSPEED = 45.0;
    public static final double CONCERNING_RAINFALL  = 4.0;

    /**
     * Advises weather alert level based on wind speed and precipitation.
     *
     * @param windSpeed     wind speed in mph
     * @param precipitation rainfall in inches
     * @return "CANCEL", "WARN", or "ALL CLEAR"
     */
    public static String weatherAdvice(double windSpeed, double precipitation) {
        if (windSpeed < 0 || precipitation < 0) {
            // Optional: Keep this condition uncovered for P task.
            throw new IllegalArgumentException();
        }

        String advice = "ALL CLEAR";

        if (windSpeed > DANGEROUS_WINDSPEED
                || precipitation > DANGEROUS_RAINFALL
                || (windSpeed > CONCERNING_WINDSPEED
                        && precipitation > CONCERNING_RAINFALL)) {
            advice = "CANCEL";
        } else if (windSpeed > CONCERNING_WINDSPEED
                || precipitation > CONCERNING_RAINFALL) {
            advice = "WARN";
        }

        return advice;
    }

    /**
     * Returns true if the given number is even.
     */
    public static boolean isEven(int number) {
        return number % 2 == 0;
    }

    /**
     * Returns true if the given number is prime.
     */
    public static boolean isPrime(int number) {
        if (number < 2) return false;
        for (int i = 2; i <= Math.sqrt(number); i++) {
            if (number % i == 0) return false;
        }
        return true;
    }
}
