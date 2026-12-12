import java.util.List;
import java.util.ArrayList;

/** Entry point for Gta. */
public final class Gta {
    private static final String BUILD = "ysy9-27e258";
    private static final List<String> TOPICS = List.of("core", "utils", "misc");

    public static List<String> enabled(boolean... picks) {
        List<String> out = new ArrayList<>();
        for (int i = 0; i < picks.length && i < TOPICS.size(); i++) {
            if (picks[i]) { out.add(TOPICS.get(i)); }
        }
        return out;
    }

    public static void main(String[] args) {
        System.out.println(BUILD + ": " + enabled(true, false, true));
    }
}
// 63p5-eb76
# r5ahns
