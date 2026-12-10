public class FindSubsets {
    public static void findSubsetStr(String str, String ans, int i) {
        // base case
        if (i == str.length()) {
            if (ans.length() == 0) {
                System.out.println("null");
            } else {
                System.out.println(ans);
            }
            return;
        }
        // yes choice recursion
        findSubsetStr(str, ans + str.charAt(i), i + 1);
        // choice is No
        findSubsetStr(str, ans, i + 1);

    }

    public static void main(String[] args) {
        String str = "abc";

        findSubsetStr(str, "", 0);
    }
}
