public class Problem6 {

    public static int[] linearSearchMatch(int[] bands, int target) {
        int comps = 0;
        for (int i = 0; i < bands.length; i++) {
            comps++;
            if (bands[i] == target) {
                return new int[]{1, comps}; // found
            }
        }
        return new int[]{0, comps}; // not found
    }

    public static void binarySearchFloorCeil(int[] sortedBands, int target) {
        int low = 0;
        int high = sortedBands.length - 1;
        int floor = -1;
        int ceil = -1;
        int comps = 0;

        while (low <= high) {
            int mid = low + (high - low) / 2;
            comps++;

            if (sortedBands[mid] == target) {
                floor = sortedBands[mid];
                ceil = sortedBands[mid];
                break;
            } else if (sortedBands[mid] < target) {
                floor = sortedBands[mid];
                low = mid + 1;
            } else {
                ceil = sortedBands[mid];
                high = mid - 1;
            }
        }

        System.out.println("Binary floor(" + target + "): " + floor + ", ceiling: " + ceil + " (" + comps + " comps)");
    }

    public static void main(String[] args) {
        int[] unsortedRisks = {25, 10, 100, 50};
        int[] sortedRisks = {10, 25, 50, 100};
        int threshold = 30;

        int[] linearRes = linearSearchMatch(unsortedRisks, threshold);
        if (linearRes[0] == 0) {
            System.out.println("Linear: threshold=" + threshold + " -> not found (" + linearRes[1] + " comps)");
        }

        binarySearchFloorCeil(sortedRisks, threshold);
    }
}