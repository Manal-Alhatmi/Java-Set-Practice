import java.util.HashSet;
import java.util.Set;

class SkillAnalyzer {
    public Set<String> findUniqueSkills(Set<String> candidateASkills, Set<String> candidateBSkills) {
        Set<String> union = new HashSet<>(candidateASkills);
        union.addAll(candidateBSkills);

        Set<String> intersection = new HashSet<>(candidateASkills);
        intersection.retainAll(candidateBSkills);

        union.removeAll(intersection);

        return union;
    }
    }