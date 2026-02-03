import java.util.ArrayList;

public class RemoveAnimalDuplicates {
    public static void main(String[] args) {

        ArrayList<String> animals = new ArrayList<>();
        animals.add("Cat");
        animals.add("Dog");
        animals.add("Cat");

        ArrayList<String> unique = new ArrayList<>();

        for (String a : animals) {
            if (!unique.contains(a)) {
                unique.add(a);
            }
        }

        System.out.println(unique);
    }
}
