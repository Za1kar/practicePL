import java.util.ArrayList;

public class FindRoseIndex {
    public static void main(String[] args) {

        ArrayList<String> flowers = new ArrayList<>();
        flowers.add("Rose");
        flowers.add("Lily");
        flowers.add("Rose");

        System.out.println(flowers.indexOf("Rose"));
        System.out.println(flowers.lastIndexOf("Rose"));
    }
}
