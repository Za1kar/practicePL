import java.util.ArrayList;

public class ArrayToArrayList {
    public static void main(String[] args) {

        int[] nums = {1, 2, 3};
        ArrayList<Integer> list = new ArrayList<>();

        for (int n : nums) {
            list.add(n);
        }

        System.out.println(list);
    }
}
