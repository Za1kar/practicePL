import java.util.ArrayList;

public class NestedDepartments {
    public static void main(String[] args) {

        ArrayList<ArrayList<String>> departments = new ArrayList<>();

        ArrayList<String> it = new ArrayList<>();
        it.add("John");

        departments.add(it);

        System.out.println(departments);
    }
}
