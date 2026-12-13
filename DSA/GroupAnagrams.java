import java.util.*;

public class GroupAnagrams {
    public static void main(String[] args) {
        String[] input = new String[]{"eat","tea","tan","ate","nat","bat"};
        System.out.println(groupAnagrams(input));
    }

    public static List<List<String>> groupAnagrams(String[] input){
        // for each string create a 26 size array and map the char to the array and increment if necessary
        // convert the array to string and add to hashmap
        Map<String, List<String>> anagramsGrouping = new HashMap<>();
        for(String s: input){
            int[] frequency = new int[26];
            for(char c: s.toCharArray()){
                int index = c - 'a';
                frequency[index]++;
            }
            String key = Arrays.toString(frequency);
            anagramsGrouping.computeIfAbsent(key, (_key) -> new ArrayList<>()).add(s);
        }
        return new ArrayList<>(anagramsGrouping.values());
    }
}
