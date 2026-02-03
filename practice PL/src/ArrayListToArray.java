import java.util.ArrayList;

public class ArrayListToArray {
    public static void main(String[] args) {

        ArrayList<String> cities = new ArrayList<>();
        cities.add("Paris");
        cities.add("London");

        String[] arr = cities.toArray(new String[0]);

        for (String c : arr) {
            System.out.println(c);
        }
    }
}
