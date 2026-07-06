import java.util.Arrays;
import java.util.HashMap;

public class CountOccurrenceOfAnnagram {
    int search(String pat, String txt) {

        HashMap<Character, Integer> map = new HashMap<>();

        for (char ch : pat.toCharArray()) {
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }

        int count = map.size();
        int i = 0, j = 0;
        int k = pat.length();
        int ans = 0;

        while (j < txt.length()) {

            char ch = txt.charAt(j);

            if (map.containsKey(ch)) {
                map.put(ch, map.get(ch) - 1);

                if (map.get(ch) == 0) {
                    count--;
                }
            }

            if (j - i + 1 < k) {
                j++;
            } else if (j - i + 1 == k) {

                if (count == 0) {
                    ans++;
                }

                char left = txt.charAt(i);

                if (map.containsKey(left)) {
                    map.put(left, map.get(left) + 1);

                    if (map.get(left) == 1) {
                        count++;
                    }
                }

                i++;
                j++;
            }
        }

        return ans;
    }

    public int search1(String pat, String txt) {
        int k = pat.length();
        int n = txt.length();

        int[] patFreq = new int[256];
        int[] winFreq = new int[256];

        for (int i = 0; i < k; i++) {
            patFreq[pat.charAt(i)]++;
            winFreq[txt.charAt(i)]++;
        }

        int count = 0;

        if (Arrays.equals(patFreq, winFreq))
            count++;

        for (int i = k; i < n; i++) {
            winFreq[txt.charAt(i)]++;
            winFreq[txt.charAt(i - k)]--;

            if (Arrays.equals(patFreq, winFreq))
                count++;
        }

        return count;
    }
}
