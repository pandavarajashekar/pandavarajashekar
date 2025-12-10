import java.util.HashMap;
import java.util.Map;

public class MultiplesCounter {
    public static void main(String[] args) {
        int[] numbers = {1, 2, 8, 9, 12, 46, 76, 82, 15, 20, 30};
        int[] divisors = {1, 2, 3, 4, 5, 6, 7, 8, 9};

        Map<Integer, Integer> countMap = new HashMap<>();
        for (int d : divisors) {
            countMap.put(d, 0);
        }
        for (int d : divisors) {
            int count = 0;
            for (int num : numbers) {
                if (num % d == 0) {
                    count++;
                }
            }
            countMap.put(d, count);
        }
        System.out.println(countMap);
    }
}
