import java.util.HashSet;
import java.util.List;
import java.util.Arrays;

class EventSecurity {
    private HashSet<String> vipList = new HashSet<>(Arrays.asList("Alice", "Bob", "Charlie"));

    public boolean containsNonVip(List<String> attendees) {
        for (String attendee : attendees) {
            if (!vipList.contains(attendee)) {
                return true;
            }
        }
        return false;
    }
}