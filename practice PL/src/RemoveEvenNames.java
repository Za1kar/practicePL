import java.util.ArrayList;

public class RemoveEvenNames {
    public static void main(String[] args) {

        ArrayList<String> names = new ArrayList<>();
        names.add("Alex");
        names.add("John");

        names.removeIf(name -> name.length() % 2 == 0);

        System.out.println(names);
    }
}
