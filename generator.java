import java.util.Random;
import java.util.Arrays;

public class generator {
    private int n;
    private Random rand;

    public generator(int n) {
        this.n = n;
        this.rand = new Random();
    }

    public int[] generate() {
        int[] a = new int[n];
        int count = 0;
        while (count < n) {
            int v = rand.nextInt(4 * n) + 1;
            boolean found = false;
            for (int j = 0; j < count; j++) {
                if (a[j] == v) {
                    found = true;
                }
            }
            if (!found) {
                a[count] = v;
                count++;
            }
        }
        return a;
    }
}