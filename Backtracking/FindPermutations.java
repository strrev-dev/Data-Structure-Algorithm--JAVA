public class FindPermutations {

    public static void findPermutations(String str, String ans) {
        // Base Case: All characters have been placed
        if (str.length() == 0) {
            System.out.println(ans);
            return;
        }

        // Recursion: Try every character in 'str' at the current position
        for (int i = 0; i < str.length(); i++) {
            char curr = str.charAt(i);

            // Remove the chosen character 'curr' from 'str'
            // Example: "abcde" removing 'c' (index 2) -> "ab" + "de" = "abde"
            String newStr = str.substring(0, i) + str.substring(i + 1);

            // Explore remaining characters with 'curr' added to 'ans'
            findPermutations(newStr, ans + curr);
        }
    }

    public static void main(String[] args) {
        String str = "abc";
        findPermutations(str, "");
    }
}
