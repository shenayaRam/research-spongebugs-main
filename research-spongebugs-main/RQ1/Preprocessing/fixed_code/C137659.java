public class C137659 {
    private int roundWinner;

    public C137659() {
        // Hide the implicit public one
    }

    public static int getRoundsWon(double[] guessPrice, double exactPrice) {
        double minValue = Math.abs(exactPrice - guessPrice[0]);
        for (int k = 1; k < guessPrice.length; k++) {
            double diff = Math.abs(exactPrice - guessPrice[k]);
            if (diff < minValue) {
                minValue = diff;
                roundWinner = k;
            }
        }
        return roundWinner;
    }

    public static void main(String[] args) {
        // Example usage
        double[] guessPrices = {10.0, 20.0, 30.0};
        double exactPrice = 15.0;
        int result = getRoundsWon(guessPrices, exactPrice);
        System.out.println("The player who won is round " + (result + 1)); // Adjusting to account for index
    }
}