import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.Arrays;

class UserManagement {
    private Set<String> approvedUsers = new HashSet<>(Arrays.asList("a@test.com", "b@test.com", "c@test.com"));
    
    public void removeUsers(List<String> emailsToRemove) {
        approvedUsers.removeAll(emailsToRemove);
    }

    public Set<String> getApprovedUsers() {
        return approvedUsers;
    }
}