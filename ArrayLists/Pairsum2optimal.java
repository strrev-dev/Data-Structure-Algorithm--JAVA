import java.util.ArrayList;

public class Pairsum2optimal {

    public static boolean pairSum2(ArrayList<Integer> list, int target) {
        int n = list.size();
        int bp = -1; // Breaking point (index of largest element)

        for (int i = 0; i < n - 1; i++) {
            if (list.get(i) > list.get(i + 1)) {
                bp = i;
                break;
            }
        }

        // If not rotated, largest element is at the end (n - 1)
        if (bp == -1) {
            bp = n - 1;
        }

        int lp = (bp + 1) % n; // Smallest element
        int rp = bp;           // Largest element

        while (lp != rp) {
            int sum = list.get(lp) + list.get(rp);

            if (sum == target) {
                return true;
            } else if (sum < target) {
                lp = (lp + 1) % n;
            } else {
                rp = (n + rp - 1) % n;
            }
        }

        return false;
    }

    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();
        // Sorted & rotated version of [6, 8, 9, 10, 11, 15]
        list.add(11);
        list.add(15);
        list.add(6);
        list.add(8);
        list.add(9);
        list.add(10);

        int target = 16;
        System.out.println(pairSum2(list, target)); // true (6 + 10 = 16)
    }
}
