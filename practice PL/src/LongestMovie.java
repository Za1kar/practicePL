import java.util.ArrayList;

public class LongestMovie {
    public static void main(String[] args) {

        ArrayList<String> movies = new ArrayList<>();
        movies.add("Titanic");
        movies.add("Inception");
        movies.add("The Lord of the Rings");

        String longest = movies.get(0);

        for (String movie : movies) {
            if (movie.length() > longest.length()) {
                longest = movie;
            }
        }

        System.out.println(longest);
    }
}
