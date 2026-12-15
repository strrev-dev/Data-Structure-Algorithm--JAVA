import java.util.ArrayList;

public class ContainerWMWater {
    public static int maxArea(ArrayList<Integer> height) {
        int left = 0;
        int right = height.size() - 1;
        int maxwater = 0;

        while (left < right) {
            int width = right - left;
            int min_height = Math.min(height.get(left), height.get(right));
            int currwater = width * min_height;

            maxwater = Math.max(maxwater, currwater);

            if (height.get(left) < height.get(right)) {
                left++;
            } else {
                right--;
            }

        }
        return maxwater;
    }

    public static void main(String[] args) {
        ArrayList<Integer> List = new ArrayList<>();
// height of each container boundary
        List.add(1);
        List.add(8);
        List.add(6);
        List.add(2);
        List.add(5);
        List.add(4);
        List.add(8);
        List.add(3);
        List.add(7);
        System.out.println("Maxwater int the container is : " + maxArea(List));

    }

}
