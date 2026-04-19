public class Scenario {

    public static void main(String[] args) {
        String[] categories = {"Fiction", "Nepali"};

        String[][] titles = new String[2][1];
        double[][] prices = new double[2][1];

        titles[0][0] = "The Alchemist";
        prices[0][0] = 599.5;

        titles[1][0] = "Asahamati";
        prices[1][0] = 750.0;

        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 1; j++) {
                System.out.println(categories[i] + ": " + titles[i][j] + " - " + prices[i][j]);
            }
        }
    }
}