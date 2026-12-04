import java.lang.management.ManagementFactory;
import java.lang.management.ThreadMXBean;

public class Harness {
    private Sorter sorter;
    private int trials;
    private ThreadMXBean bean;

    public Harness(Sorter sorter, int trials) {
        this.sorter = sorter;
        this.trials = trials;
        this.bean = ManagementFactory.getThreadMXBean();
    }

    public void warmup() {
        for (int t = 0; t < 50; t++) {
            int[] a = new generator(1000).generate();
            sorter.sort(a);
        }
    }

    public void header() {
        System.out.printf("%6s %10s %12s %10s %10s %10s %10s %10s%n",
            "n", "min", "mean", "max", "best", "worst", "cpu ms", "wall ms");
    }

    public void run(int n) {
        long min = Long.MAX_VALUE;
        long max = 0;
        long total = 0;
        long cputotal = 0;
        long walltotal = 0;
        for (int t = 0; t < trials; t++) {
            int[] a = new generator(n).generate();
            long cpustart = bean.getCurrentThreadCpuTime();
            long wallstart = System.nanoTime();
            long c = sorter.sort(a);
            long wallend = System.nanoTime();
            long cpuend = bean.getCurrentThreadCpuTime();
            cputotal += cpuend - cpustart;
            walltotal += wallend - wallstart;
            total += c;
            if (c < min) {
                min = c;
            }
            if (c > max) {
                max = c;
            }
        }
        double mean = (double) total / trials;
        double cpums = cputotal / 1000000.0 / trials;
        double wallms = walltotal / 1000000.0 / trials;
        long best = sorted(n);
        long worst = reversed(n);
        System.out.printf("%6d %10d %12.1f %10d %10d %10d %10.3f %10.3f%n",
            n, min, mean, max, best, worst, cpums, wallms);
    }

    private long sorted(int n) {
        int[] a = new generator(n).generate();
        sorter.sort(a);
        return sorter.sort(a);
    }

    private long reversed(int n) {
        int[] a = new generator(n).generate();
        sorter.sort(a);
        for (int i = 0; i < n / 2; i++) {
            int temp = a[i];
            a[i] = a[n - 1 - i];
            a[n - 1 - i] = temp;
        }
        return sorter.sort(a);
    }
}