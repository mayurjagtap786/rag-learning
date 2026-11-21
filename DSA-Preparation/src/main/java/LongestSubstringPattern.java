import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class LongestSubstringPattern {

    public static void main(String[] args) {
        String str = "abba";

        int maxLength = longestSubstringUsingMap(str);

        System.out.println("MaxLength :"+maxLength);
    }

    public static int longestSubstringUsingSet(String str){

        int left=0, maxLength=0;
        Set<Character> set = new HashSet<>();

        for(int right = 0 ; right< str.length(); right++){

            while(set.contains(str.charAt(right))){
                set.remove(str.charAt(left));
                left++;
            }
            set.add(str.charAt(right));
            maxLength = Math.max(maxLength, right - left +1);
        }
        return maxLength;
    }

    public static int longestSubstringUsingMap(String str){

        Map<Character, Integer> lastSeen = new HashMap<>();
        int left=0, maxLength=0;

        for(int right = 0 ; right< str.length(); right++){

            char ch = str.charAt(right);
            if(lastSeen.containsKey(ch)){
                left = Math.max(left,lastSeen.get(ch) +1);
            }
            lastSeen.put(ch,right);
            maxLength = Math.max(maxLength,right - left + 1);

        }
        return maxLength;
    }
}
