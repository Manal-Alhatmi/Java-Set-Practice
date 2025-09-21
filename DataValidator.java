import java.util.HashSet;
import java.util.Set;

class DataValidator {
    public boolean hasDuplicates(String[] items) {
        Set<String> seenItems = new HashSet<>();
        for (String item : items) {
            if (!seenItems.add(item)) {
                return true;
            }
        }        return false;
    }
}