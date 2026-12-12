import java.io.PrintStream;

public class GridWays {
    public static int printGridWays(int i, int j, int n, int m) {
        //base call

        if (i == n - 1 && j == m - 1) {
            return 1;
        }
        // 2nd base case

        else if (i == n || j ==m) {
            return 0;
        }
        // recursive call
        int w1 = printGridWays(i + 1, j, n, m);
        int w2 = printGridWays(i, j + 1, n, m);
        return w1 + w2;
    }

    public static void main(String[] args) {
        int n = 3, m = 3;
        System.out.print(printGridWays(0, 0, n, m));
    }
}
