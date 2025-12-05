package h2;
import java.util.Arrays;
public class H2_main {
    public static void main(String[] args) {
        int[] a = {2, 7, 1, 9};
        int[] b_ungleich = {5, 6, 7};
        int[] b_gleich = {2, 7, 1, 9};

        int[] ergebnis = change(a, b_ungleich, 2, 4);
        System.out.println("Test ungleich "+Arrays.toString(ergebnis));
        int[] ergebnis2 = change(a, b_gleich, 2, 4);
        System.out.println("Test gleich "+Arrays.toString(ergebnis2));
        int[] ergebnis3 = change(a, b_gleich, 3, 2);
        System.out.println("Test start>ende "+Arrays.toString(ergebnis3));



    }
    public static int[] change(int [] a, int b [], int start, int end) {
        if (end <= start) {
            return new int[0];

        }
        if (Arrays.compare(a, b) != 0) {
            int[] kopie =Arrays.copyOf(a,a.length);
            return kopie;
        }
        else {
            Arrays.sort(a);
           return Arrays.copyOfRange(a,start,end);
        }

    }
}
