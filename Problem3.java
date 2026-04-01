import java.util.Arrays;

class Trade {
    String id;
    int volume;

    public Trade(String id, int volume) {
        this.id = id;
        this.volume = volume;
    }

    @Override
    public String toString() {
        return id.replace("trade", "") + ":" + volume;
    }
}

public class Problem3 {

    public static void mergeSort(Trade[] array, int left, int right) {
        if (left < right) {
            int mid = left + (right - left) / 2;
            mergeSort(array, left, mid);
            mergeSort(array, mid + 1, right);
            merge(array, left, mid, right);
        }
    }

    private static void merge(Trade[] array, int left, int mid, int right) {
        int n1 = mid - left + 1;
        int n2 = right - mid;

        Trade[] L = new Trade[n1];
        Trade[] R = new Trade[n2];

        for (int i = 0; i < n1; ++i)
            L[i] = array[left + i];
        for (int j = 0; j < n2; ++j)
            R[j] = array[mid + 1 + j];

        int i = 0, j = 0;
        int k = left;
        while (i < n1 && j < n2) {
            if (L[i].volume <= R[j].volume) {
                array[k] = L[i];
                i++;
            } else {
                array[k] = R[j];
                j++;
            }
            k++;
        }

        while (i < n1) {
            array[k] = L[i];
            i++;
            k++;
        }

        while (j < n2) {
            array[k] = R[j];
            j++;
            k++;
        }
    }

    public static void quickSort(Trade[] array, int low, int high) {
        if (low < high) {
            int pi = partition(array, low, high);
            quickSort(array, low, pi - 1);
            quickSort(array, pi + 1, high);
        }
    }

    private static int partition(Trade[] array, int low, int high) {
        int pivot = array[high].volume;
        int i = (low - 1);
        for (int j = low; j < high; j++) {
            if (array[j].volume >= pivot) { // Descending order
                i++;
                Trade temp = array[i];
                array[i] = array[j];
                array[j] = temp;
            }
        }
        Trade temp = array[i + 1];
        array[i + 1] = array[high];
        array[high] = temp;
        return i + 1;
    }

    public static Trade[] mergeSortedLists(Trade[] morning, Trade[] afternoon) {
        Trade[] merged = new Trade[morning.length + afternoon.length];
        int i = 0, j = 0, k = 0;

        while (i < morning.length && j < afternoon.length) {
            if (morning[i].volume <= afternoon[j].volume) {
                merged[k++] = morning[i++];
            } else {
                merged[k++] = afternoon[j++];
            }
        }

        while (i < morning.length) {
            merged[k++] = morning[i++];
        }
        while (j < afternoon.length) {
            merged[k++] = afternoon[j++];
        }

        return merged;
    }

    public static int computeTotalVolume(Trade[] array) {
        int total = 0;
        for (Trade trade : array) {
            total += trade.volume;
        }
        return total;
    }

    public static void main(String[] args) {
        Trade[] trades = {
            new Trade("trade3", 500),
            new Trade("trade1", 100),
            new Trade("trade2", 300)
        };

        Trade[] mergeTrades = Arrays.copyOf(trades, trades.length);
        mergeSort(mergeTrades, 0, mergeTrades.length - 1);
        System.out.println("MergeSort: " + Arrays.toString(mergeTrades));

        Trade[] quickTrades = Arrays.copyOf(trades, trades.length);
        quickSort(quickTrades, 0, quickTrades.length - 1);
        System.out.println("QuickSort (desc): " + Arrays.toString(quickTrades));

        Trade[] morning = {new Trade("trade1", 100), new Trade("trade2", 300)};
        Trade[] afternoon = {new Trade("trade3", 500)};
        Trade[] merged = mergeSortedLists(morning, afternoon);
        System.out.println("Merged morning+afternoon total: " + computeTotalVolume(merged));
    }
}