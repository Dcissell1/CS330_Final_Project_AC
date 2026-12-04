public class Main {
    public static void main(String[] args) {
    	int[] sizes = {250, 500, 1000, 2000, 4000, 8000, 16000, 32000};
        System.out.println("Insertion sort");
        Harness h1 = new Harness(new InsertionSort(), 30);
        h1.warmup();
        h1.header();
        for (int i = 0; i < sizes.length; i++) {
            h1.run(sizes[i]);
        }
        System.out.println();
        System.out.println("Merge sort");
        Harness h2 = new Harness(new MergeSort(), 30);
        h2.warmup();
        h2.header();
        for (int i = 0; i < sizes.length; i++) {
            h2.run(sizes[i]);
        }
    }
}