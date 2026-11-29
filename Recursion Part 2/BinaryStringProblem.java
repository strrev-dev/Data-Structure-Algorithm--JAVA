import java.util.Scanner;

public class BinaryStringProblem {
    public static void printBinStrings(int n, int lastPlace, String str) {
        // Base Case: When n reaches 0, we have built a valid string of length N
        if (n == 0) {
            System.out.println(str);
            return;
        }

        // Choice 1: We can ALWAYS place '0' regardless of what lastPlace was
        printBinStrings(n - 1, 0, str + "0");

        // Choice 2: We can ONLY place '1' if the previous character was '0'
        if (lastPlace == 0) {
            printBinStrings(n - 1, 1, str + "1");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the length of binary strings (n): ");
        int n = sc.nextInt();

        // Start with lastPlace = 0 so the first position is free to be either '0' or '1'
        printBinStrings(n, 0, "");
        sc.close();
    }
}