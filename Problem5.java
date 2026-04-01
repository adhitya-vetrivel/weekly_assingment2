import java.util.Arrays;

public class Problem5 {

    // Returns [first_index, comparisons]
    public static int[] linearSearchFirst(String[] logs, String target) {
        int comparisons = 0;
        for (int i = 0; i < logs.length; i++) {
            comparisons++;
            if (logs[i].equals(target)) {
                return new int[]{i, comparisons};
            }
        }
        return new int[]{-1, comparisons};
    }

    // Returns [first_index, comparisons, count]
    public static int[] binarySearchExactMatch(String[] logs, String target) {
        int low = 0;
        int high = logs.length - 1;
        int comparisons = 0;
        int firstIndex = -1;

        // Find first occurrence
        while (low <= high) {
            int mid = low + (high - low) / 2;
            comparisons++;
            int cmp = logs[mid].compareTo(target);
            
            if (cmp == 0) {
                firstIndex = mid;
                high = mid - 1; // look left
            } else if (cmp < 0) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }

        if (firstIndex == -1) {
            return new int[]{-1, comparisons, 0};
        }

        // Count occurrences
        int count = 0;
        int i = firstIndex;
        while (i < logs.length && logs[i].equals(target)) {
            count++;
            i++;
        }

        return new int[]{firstIndex, comparisons, count};
    }

    public static void main(String[] args) {
        String[] logs = {"accB", "accA", "accB", "accC"};
        
        // Sorting for binary search
        String[] sortedLogs = Arrays.copyOf(logs, logs.length);
        Arrays.sort(sortedLogs);
        
        String target = "accB";
        
        int[] linearResult = linearSearchFirst(logs, target);
        System.out.println("Linear first " + target + ": index " + linearResult[0] + " (" + linearResult[1] + " comparisons)");
        
        int[] binaryResult = binarySearchExactMatch(sortedLogs, target);
        System.out.println("Binary " + target + ": index " + binaryResult[0] + " (" + binaryResult[1] + " comparisons), count=" + binaryResult[2]);
    }
}