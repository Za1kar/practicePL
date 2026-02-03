import java.util.ArrayList;

public class SecondLongestMovie {
    public static void main(String[] args) {

        ArrayList<String> movies = new ArrayList<>();
        movies.add("Titanic");
        movies.add("Avatar");
        movies.add("Inception");

        movies.sort((a, b) -> b.length() - a.length());
        System.out.println(movies.get(1));
    }
}
