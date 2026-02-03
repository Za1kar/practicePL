import java.util.ArrayList;
import java.util.Collections;

public class RotateDays {
    public static void main(String[] args) {

        ArrayList<String> days = new ArrayList<>();
        days.add("Mon");
        days.add("Tue");
        days.add("Wed");

        Collections.rotate(days, 2);
        System.out.println(days);
    }
}
