import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

public class Q53 {
    public static void main(String[] args) {
        Integer[] arr = {1, 2, 2, 3, 4, 4};

        // Set<Integer> set = new LinkedHashSet<>(Arrays.asList(arr));

        // System.out.println(set); // [1, 2, 3, 4]

        removeDublicate(arr);
    }

    public static void removeDublicate(Integer[] arr){
        List<Integer> list = new ArrayList<>();

        for (int num : arr) {
            if (!list.contains(num)) {
                list.add(num);
            }
        }

        System.out.println(list); // [1, 2, 3, 4]
    }
}
