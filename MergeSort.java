public class MergeSort implements Sorter {
    private long count;

    public long sort(int[] a) {
        count = 0;
        mergesort(a);
        return count;
    }

    private void mergesort(int[] a) {
        int n = a.length;
        if (n > 1) {
            int[] b = new int[n / 2];
            int[] c = new int[n - n / 2];
            for (int i = 0; i < b.length; i++) {
                b[i] = a[i];
            }
            for (int i = 0; i < c.length; i++) {
                c[i] = a[n / 2 + i];
            }
            mergesort(b);
            mergesort(c);
            merge(b, c, a);
        }
    }

    private void merge(int[] b, int[] c, int[] a) {
        int i = 0;
        int j = 0;
        int k = 0;
        while (i < b.length && j < c.length) {
            count++;
            if (b[i] <= c[j]) {
                a[k] = b[i];
                i++;
            } else {
                a[k] = c[j];
                j++;
            }
            k++;
        }
        while (i < b.length) {
            a[k] = b[i];
            i++;
            k++;
        }
        while (j < c.length) {
            a[k] = c[j];
            j++;
            k++;
        }
    }
}