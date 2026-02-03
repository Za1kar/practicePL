import java.util.ArrayList;

public class FindCommonCountries {
    public static void main(String[] args) {

        ArrayList<String> a = new ArrayList<>();
        a.add("USA");
        a.add("France");

        ArrayList<String> b = new ArrayList<>();
        b.add("France");
        b.add("Germany");

        for (String c : a) {
            if (b.contains(c)) {
                System.out.println(c);
            }
        }
    }
}
