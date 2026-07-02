public class FinancialForecasting {

    /**
     * Recursive method to predict future value.
     * Logic: FV = PV * (1 + rate)^n
     */
    public static double predictFutureValue(double principal, double rate, int years) {
        // Base case: No growth over 0 years
        if (years == 0) {
            return principal;
        }
        // Recursive step: Compound year by year
        return (1 + rate) * predictFutureValue(principal, rate, years - 1);
    }

    public static void main(String[] args) {
        double principal = 1000.0; // Starting amount
        double annualRate = 0.05;  // 5% growth
        int years = 10;

        double result = predictFutureValue(principal, annualRate, years);
        System.out.printf("Future value after %d years: %.2f%n", years, result);
    }
}