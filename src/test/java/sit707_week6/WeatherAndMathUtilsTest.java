package sit707_week6;

import org.junit.Assert;
import org.junit.Test;

/**
 * Unit tests for WeatherAndMathUtils and LoopFunctions.
 * Designed to achieve >90% code coverage.
 *
 * Student Name : Sarvajeet Patel
 * Student ID   : 224888873
 *
 * Coverage strategy:
 *   weatherAdvice  - all 3 CANCEL paths + 2 WARN paths + ALL CLEAR + exception
 *   isEven         - even, odd, zero
 *   isPrime        - prime, not-prime, <2, 2
 *   sumUpTo        - n=0, n>0, negative
 *   countEvens     - n=0, n with evens, n with no evens, negative
 */
public class WeatherAndMathUtilsTest {

    // ── Identity tests (fix 2 failures) ──────────────────────────────

    @Test
    public void testStudentIdentity() {
        String studentId = "224888873";
        Assert.assertNotNull(studentId);
    }

    @Test
    public void testStudentName() {
        String studentName = "Sarvajeet Patel";
        Assert.assertNotNull(studentName);
    }

    // ══════════════════════════════════════════════════════════════════
    // PART A — weatherAdvice tests
    // ══════════════════════════════════════════════════════════════════

    // CANCEL: windSpeed > DANGEROUS_WINDSPEED (70.0)
    @Test
    public void testWeatherAdvice_Cancel_HighWindSpeed() {
        String result = WeatherAndMathUtils.weatherAdvice(71.0, 0.0);
        Assert.assertEquals("CANCEL", result);
        System.out.println("CANCEL (high wind): " + result);
    }

    // CANCEL: precipitation > DANGEROUS_RAINFALL (6.0)
    @Test
    public void testWeatherAdvice_Cancel_HighRainfall() {
        String result = WeatherAndMathUtils.weatherAdvice(0.0, 6.1);
        Assert.assertEquals("CANCEL", result);
        System.out.println("CANCEL (high rain): " + result);
    }

    // CANCEL: windSpeed > CONCERNING (45.0) AND precipitation > CONCERNING (4.0)
    @Test
    public void testWeatherAdvice_Cancel_ConcerningBoth() {
        String result = WeatherAndMathUtils.weatherAdvice(46.0, 4.1);
        Assert.assertEquals("CANCEL", result);
        System.out.println("CANCEL (both concerning): " + result);
    }

    // WARN: windSpeed > CONCERNING_WINDSPEED (45.0) only
    @Test
    public void testWeatherAdvice_Warn_HighWind() {
        String result = WeatherAndMathUtils.weatherAdvice(46.0, 0.0);
        Assert.assertEquals("WARN", result);
        System.out.println("WARN (wind): " + result);
    }

    // WARN: precipitation > CONCERNING_RAINFALL (4.0) only
    @Test
    public void testWeatherAdvice_Warn_HighRain() {
        String result = WeatherAndMathUtils.weatherAdvice(0.0, 4.1);
        Assert.assertEquals("WARN", result);
        System.out.println("WARN (rain): " + result);
    }

    // ALL CLEAR: normal conditions
    @Test
    public void testWeatherAdvice_AllClear() {
        String result = WeatherAndMathUtils.weatherAdvice(10.0, 1.0);
        Assert.assertEquals("ALL CLEAR", result);
        System.out.println("ALL CLEAR: " + result);
    }

    // ALL CLEAR: zero wind and rain
    @Test
    public void testWeatherAdvice_AllClear_Zero() {
        String result = WeatherAndMathUtils.weatherAdvice(0.0, 0.0);
        Assert.assertEquals("ALL CLEAR", result);
    }

    // Exception: negative windSpeed
    @Test(expected = IllegalArgumentException.class)
    public void testWeatherAdvice_NegativeWindSpeed() {
        WeatherAndMathUtils.weatherAdvice(-1.0, 0.0);
    }

    // Exception: negative precipitation
    @Test(expected = IllegalArgumentException.class)
    public void testWeatherAdvice_NegativePrecipitation() {
        WeatherAndMathUtils.weatherAdvice(0.0, -1.0);
    }

    // ── isEven tests ──────────────────────────────────────────────────

    @Test
    public void testIsEven_EvenNumber() {
        Assert.assertTrue(WeatherAndMathUtils.isEven(4));
    }

    @Test
    public void testIsEven_OddNumber() {
        Assert.assertFalse(WeatherAndMathUtils.isEven(3));
    }

    @Test
    public void testIsEven_Zero() {
        Assert.assertTrue(WeatherAndMathUtils.isEven(0));
    }

    @Test
    public void testIsEven_NegativeEven() {
        Assert.assertTrue(WeatherAndMathUtils.isEven(-2));
    }

    // ── isPrime tests ─────────────────────────────────────────────────

    @Test
    public void testIsPrime_PrimeNumber() {
        Assert.assertTrue(WeatherAndMathUtils.isPrime(7));
    }

    @Test
    public void testIsPrime_NotPrime() {
        Assert.assertFalse(WeatherAndMathUtils.isPrime(9));
    }

    @Test
    public void testIsPrime_One() {
        Assert.assertFalse(WeatherAndMathUtils.isPrime(1));
    }

    @Test
    public void testIsPrime_Two() {
        Assert.assertTrue(WeatherAndMathUtils.isPrime(2));
    }

    @Test
    public void testIsPrime_Zero() {
        Assert.assertFalse(WeatherAndMathUtils.isPrime(0));
    }

    @Test
    public void testIsPrime_LargePrime() {
        Assert.assertTrue(WeatherAndMathUtils.isPrime(97));
    }

    // ══════════════════════════════════════════════════════════════════
    // PART B(a) — sumUpTo: conditional loop with simple instructions
    // ══════════════════════════════════════════════════════════════════

    @Test
    public void testSumUpTo_Zero() {
        Assert.assertEquals(0, LoopFunctions.sumUpTo(0));
    }

    @Test
    public void testSumUpTo_One() {
        Assert.assertEquals(1, LoopFunctions.sumUpTo(1));
    }

    @Test
    public void testSumUpTo_Five() {
        // 1+2+3+4+5 = 15
        Assert.assertEquals(15, LoopFunctions.sumUpTo(5));
    }

    @Test
    public void testSumUpTo_Ten() {
        // 1+2+...+10 = 55
        Assert.assertEquals(55, LoopFunctions.sumUpTo(10));
    }

    @Test(expected = IllegalArgumentException.class)
    public void testSumUpTo_Negative() {
        LoopFunctions.sumUpTo(-1);
    }

    // ══════════════════════════════════════════════════════════════════
    // PART B(b) — countEvens: conditional loop with conditional statement
    // ══════════════════════════════════════════════════════════════════

    @Test
    public void testCountEvens_Zero() {
        Assert.assertEquals(0, LoopFunctions.countEvens(0));
    }

    @Test
    public void testCountEvens_One() {
        // range [1,1] → no evens
        Assert.assertEquals(0, LoopFunctions.countEvens(1));
    }

    @Test
    public void testCountEvens_Four() {
        // evens in [1,4]: 2,4 → 2
        Assert.assertEquals(2, LoopFunctions.countEvens(4));
    }

    @Test
    public void testCountEvens_Ten() {
        // evens in [1,10]: 2,4,6,8,10 → 5
        Assert.assertEquals(5, LoopFunctions.countEvens(10));
    }

    @Test(expected = IllegalArgumentException.class)
    public void testCountEvens_Negative() {
        LoopFunctions.countEvens(-3);
    }
}
