
package DSA;

public class LeetCode_Q49 {

    public static java.util.List<java.util.List<String>> groupAnagrams(String[] strs) {

        java.util.HashMap<String, java.util.List<String>> map = new java.util.HashMap<>();

        for (String str : strs) {

            char[] chars = str.toCharArray();

            java.util.Arrays.sort(chars);

            String key = new String(chars);

            if (!map.containsKey(key)) {
                map.put(key, new java.util.ArrayList<>());
            }

            map.get(key).add(str);
        }

        return new java.util.ArrayList<>(map.values());
    }

    public static void main(String[] args) {

        String[] strs = {"eat", "tea", "tan", "ate", "nat", "bat"};

        java.util.List<java.util.List<String>> result = groupAnagrams(strs);

        System.out.println(result);
    }
}
