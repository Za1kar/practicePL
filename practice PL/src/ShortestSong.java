import java.util.ArrayList;

public class ShortestSong {
    public static void main(String[] args) {

        ArrayList<String> songs = new ArrayList<>();
        songs.add("Hello");
        songs.add("Sky");

        String shortest = songs.get(0);

        for (String s : songs) {
            if (s.length() < shortest.length()) {
                shortest = s;
            }
        }

        System.out.println(shortest);
    }
}
