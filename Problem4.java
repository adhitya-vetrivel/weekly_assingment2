import java.util.Arrays;

class Asset {
    String name;
    double returnRate;
    double volatility;

    public Asset(String name, double returnRate, double volatility) {
        this.name = name;
        this.returnRate = returnRate;
        this.volatility = volatility;
    }

    @Override
    public String toString() {
        return name + ":" + (int)(returnRate * 100) + "%";
    }
}

public class Problem4 {

    public static void mergeSort(Asset[] array, int left, int right) {
        if (left < right) {
            int mid = left + (right - left) / 2;
            mergeSort(array, left, mid);
            mergeSort(array, mid + 1, right);
            merge(array, left, mid, right);
        }
    }

    private static void merge(Asset[] array, int left, int mid, int right) {
        int n1 = mid - left + 1;
        int n2 = right - mid;

        Asset[] L = new Asset[n1];
        Asset[] R = new Asset[n2];

        for (int i = 0; i < n1; ++i) L[i] = array[left + i];
        for (int j = 0; j < n2; ++j) R[j] = array[mid + 1 + j];

        int i = 0, j = 0;
        int k = left;
        while (i < n1 && j < n2) {
            if (L[i].returnRate <= R[j].returnRate) { // Ascending preserve order
                array[k] = L[i];
                i++;
            } else {
                array[k] = R[j];
                j++;
            }
            k++;
        }

        while (i < n1) array[k++] = L[i++];
        while (j < n2) array[k++] = R[j++];
    }

    public static void quickSort(Asset[] array, int low, int high) {
        if (low < high) {
            int pi = partition(array, low, high);
            quickSort(array, low, pi - 1);
            quickSort(array, pi + 1, high);
        }
    }

    private static int partition(Asset[] array, int low, int high) {
        Asset pivot = array[high];
        int i = (low - 1);
        for (int j = low; j < high; j++) {
            // Sort by returnRate DESC + volatility ASC
            if (array[j].returnRate > pivot.returnRate ||
                (array[j].returnRate == pivot.returnRate && array[j].volatility < pivot.volatility)) {
                i++;
                Asset temp = array[i];
                array[i] = array[j];
                array[j] = temp;
            }
        }
        Asset temp = array[i + 1];
        array[i + 1] = array[high];
        array[high] = temp;
        return i + 1;
    }

    public static void main(String[] args) {
        Asset[] assets = {
            new Asset("AAPL", 0.12, 0.05),
            new Asset("TSLA", 0.08, 0.10),
            new Asset("GOOG", 0.15, 0.04)
        };

        Asset[] mergeAssets = Arrays.copyOf(assets, assets.length);
        mergeSort(mergeAssets, 0, mergeAssets.length - 1);
        System.out.println("Merge: " + Arrays.toString(mergeAssets));

        Asset[] quickAssets = Arrays.copyOf(assets, assets.length);
        quickSort(quickAssets, 0, quickAssets.length - 1);
        System.out.println("Quick (desc): " + Arrays.toString(quickAssets));
    }
}