import java.util.*;

class AlgorithmModule {

    Scanner sc = new Scanner(System.in);
    Random rand = new Random();

    // ================= SORT MENU =================
    public void sortMenu() {
        while (true) {
            System.out.println("\n--- Data Sorter ---");
            System.out.println("1. Manual Input");
            System.out.println("2. Random Data");
            System.out.println("3. Back");
            System.out.print("Choose: ");

            int ch = getInt();
            if (ch == 3) return;

            int[] arr = inputArray(ch);
            sortingLoop(arr);
        }
    }

    // SORT LOOP
    private void sortingLoop(int[] arr) {
        while (true) {
            System.out.println("\n1. Run Comparison");
            System.out.println("2. Back");
            System.out.print("Choose: ");

            int ch = getInt();
            if (ch == 2) return;

            runSortingComparison(arr);
        }
    }

    private int[] inputArray(int mode) {
        System.out.print("Size: ");
        int n = getInt();
        int[] arr = new int[n];

        if (mode == 1) {
            System.out.println("Enter numbers:");
            for (int i = 0; i < n; i++) arr[i] = getInt();
        } else {
            arr = rand.ints(n, 0, 1000).toArray();
        }
        return arr;
    }

    // ================= PERFORMANCE MENU =================
    public void performanceMenu() {
        while (true) {
            System.out.println("\n--- Performance Analyzer ---");
            System.out.println("1. Run Analysis");
            System.out.println("2. Back");
            System.out.print("Choose: ");

            int ch = getInt();
            if (ch == 2) return;

            runPerformance();
        }
    }

    private void runSortingComparison(int[] original) {
        int[] a1 = original.clone();
        int[] a2 = original.clone();
        int[] a3 = original.clone();

        long t1 = measure(() -> bubbleSort(a1));
        long t2 = measure(() -> mergeSort(a2, 0, a2.length - 1));
        long t3 = measure(() -> quickSort(a3, 0, a3.length - 1));

        System.out.println("\nAlgorithm\tTime(ns)");
        System.out.println("Bubble\t\t" + t1);
        System.out.println("Merge\t\t" + t2);
        System.out.println("Quick\t\t" + t3);
    }

    private void runPerformance() {

    System.out.print("Enter input size: ");
    int size = getInt();

    int[] arr = rand.ints(size, 0, 10000).sorted().toArray();

    long sortTime = measure(() -> bubbleSort(arr.clone()));
    long searchTime = measure(() -> binarySearch(arr, arr[size / 2]));

    System.out.println("\n===== Performance Result =====");
    System.out.println("Input Size\tBubble(ns)\tBinarySearch(ns)");
    System.out.println(size + "\t\t" + sortTime + "\t\t" + searchTime);
    }

    private long measure(Runnable r) {
        long start = System.nanoTime();
        r.run();
        return System.nanoTime() - start;
    }

    private int getInt() {
        while (!sc.hasNextInt()) {
            System.out.print("Enter valid number: ");
            sc.next();
        }
        return sc.nextInt();
    }

    // ===== SORTS =====
    private void bubbleSort(int[] arr) {
        for (int i = 0; i < arr.length - 1; i++)
            for (int j = 0; j < arr.length - i - 1; j++)
                if (arr[j] > arr[j + 1]) {
                    int t = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = t;
                }
    }

    private void mergeSort(int[] arr, int l, int r) {
        if (l < r) {
            int m = (l + r) / 2;
            mergeSort(arr, l, m);
            mergeSort(arr, m + 1, r);
            merge(arr, l, m, r);
        }
    }

    private void merge(int[] arr, int l, int m, int r) {
        int[] L = Arrays.copyOfRange(arr, l, m + 1);
        int[] R = Arrays.copyOfRange(arr, m + 1, r + 1);
        int i = 0, j = 0, k = l;

        while (i < L.length && j < R.length)
            arr[k++] = (L[i] <= R[j]) ? L[i++] : R[j++];
        while (i < L.length) arr[k++] = L[i++];
        while (j < R.length) arr[k++] = R[j++];
    }

    private void quickSort(int[] arr, int low, int high) {
        if (low < high) {
            int pi = partition(arr, low, high);
            quickSort(arr, low, pi - 1);
            quickSort(arr, pi + 1, high);
        }
    }

    private int partition(int[] arr, int low, int high) {
        int pivot = arr[high], i = low - 1;
        for (int j = low; j < high; j++)
            if (arr[j] < pivot) {
                i++;
                int t = arr[i]; arr[i] = arr[j]; arr[j] = t;
            }
        int t = arr[i + 1]; arr[i + 1] = arr[high]; arr[high] = t;
        return i + 1;
    }

    private int binarySearch(int[] arr, int key) {
        int l = 0, r = arr.length - 1;
        while (l <= r) {
            int m = (l + r) / 2;
            if (arr[m] == key) return m;
            if (arr[m] < key) l = m + 1;
            else r = m - 1;
        }
        return -1;
    }
}