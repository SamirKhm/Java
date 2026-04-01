import java.util.HashMap;
import java.util.Set;

public class HashMap_JCF {
    public static void main(String[] args) {

        // Create HashMap
        HashMap<String, Integer> map = new HashMap<>();

        // PUT (add/update)
        map.put("Java", 1);
        map.put("Python", 2);
        map.put("Java", 3); // updates value

        // GET
        System.out.println("Java: " + map.get("Java")); // 3

        // CONTAINS KEY
        System.out.println("Contains Python? " + map.containsKey("Python")); // true

        // REMOVE
        // map.remove("Python");
        // System.out.println("Contains Python? " + map.containsKey("Python")); // false

        // // CLEAR
        // map.clear();

        // // CHECK EMPTY
        // System.out.println("Is map empty? " + map.isEmpty()); // true

        // Get keys as a Set
        Set<String> keys = map.keySet();

        // Iterate over keys
        for (String key : keys) {
            System.out.println(key + " -> " + map.get(key));
         }

    }
}