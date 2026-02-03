import java.util.Random;

/**
 * Generates 10,000 random integers and inserts them into a Hash Table and calculates
 * the average probing for both linear and quadratic insertion over a set amount of tests,
 * for varying amount of load factors.
 * @author Nicholas Webb
 * @version 2024-05-01
 */
public class Exercise20_18 {

    /**
     * Main method to declare load factor and test counter. Generates a Hash Table
     * And tabulates the total probes of each insert and takes the average compared
     * to the amount of trials.
     * @param args Command-line arguments (Not used).
     */
    public static void main(String[] args) {
        double[] loadFactor = {0.1, 0.2, 0.3, 0.4, 0.5, 0.6, 0.7, 0.8, 0.9};
        int testCount = 10;

        for (double load : loadFactor) {
            System.out.println("Starting with load factor of " + load);
            int linearProbe = 0;
            int quadraticProbe = 0;

            for (int t = 0; t < testCount; t++) {
                MyHashMap hashMap = new MyHashMap((int)(10000 / load));
                Random random = new Random();
                for (int i = 0; i < 10000; i++) {
                    int element = random.nextInt(1000000);
                    hashMap.put(element);

                    linearProbe += hashMap.getLinearProbes(element);
                    quadraticProbe += hashMap.getQuadraticProbes(element);
                }
            }
            System.out.println(String.format("%d trials with Load factor: %.1f", testCount, load));
            System.out.println(String.format("Average linear probe insertion is %.2f", (float)linearProbe / testCount));
            System.out.println(String.format("Average quadratic probe insertion is %.2f\n", (float)quadraticProbe / testCount));
        }
    }
}