public class InsertionSort implements Sorter {
    public long sort(int[] a) {
        long count = 0;
        for (int i = 1; i < a.length; i++) {
            int v = a[i];
            int j = i - 1;
            while (j >= 0) {
                count++;
                if (a[j] > v) {
                    a[j + 1] = a[j];
                    j--;
                } else {
                    break;
                }
            }
            a[j + 1] = v;

        }
        return count;
    }
}