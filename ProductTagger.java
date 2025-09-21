import java.util.Set;

class ProductTagger {
    
    public boolean isSubset(Set<String> setA, Set<String> setB) {
        return setB.containsAll(setA);
    }
}