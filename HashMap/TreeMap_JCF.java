import java.util.LinkedHashMap;
import java.util.Map;

public class TreeMap_JCF {
    public static void main(String[] args) {

        // Create LinkedHashMap
        LinkedHashMap<String, Integer> map = new LinkedHashMap<>();

        // PUT (insertion order maintained)
        map.put("Java", 10);
        map.put("Python", 20);
        map.put("C++", 30);
        map.put("Java", 50); // update (order same)

        // GET
        System.out.println("Java: " + map.get("Java"));

        // CONTAINS KEY
        System.out.println("Contains Python? " + map.containsKey("Python"));

        // REMOVE
        map.remove("C++");

        // ITERATION using entrySet()
        System.out.println("\nIteration:");
        for (Map.Entry<String, Integer> entry : map.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }

        // CLEAR
        map.clear();
        System.out.println("\nIs Empty? " + map.isEmpty());
    }
}