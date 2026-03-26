package CoreJavaTraning;

public class FibonacciSeries {
    public static void main(String[] args) {

        int n = 10;   // Number of terms
        int a = 0, b = 1;

        for (int i = 2; i < n; i++) {
            int c = a + b;
            System.out.print(c + " ");
            a = b;
            b = c;
        }
    }
}


