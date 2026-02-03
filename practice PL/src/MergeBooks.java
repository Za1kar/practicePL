import java.util.ArrayList;

public class MergeBooks {
    public static void main(String[] args) {

        ArrayList<String> books1 = new ArrayList<>();
        books1.add("Harry Potter");
        books1.add("Hobbit");

        ArrayList<String> books2 = new ArrayList<>();
        books2.add("Hobbit");
        books2.add("Sherlock");

        for (String book : books2) {
            if (!books1.contains(book)) {
                books1.add(book);
            }
        }

        System.out.println(books1);
    }
}
