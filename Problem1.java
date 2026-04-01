import java.util.ArrayList;
import java.util.List;

class Transaction {
    String id;
    double fee;
    String timestamp;

    public Transaction(String id, double fee, String timestamp) {
        this.id = id;
        this.fee = fee;
        this.timestamp = timestamp;
    }

    @Override
    public String toString() {
        return id + ":" + fee + "@" + timestamp;
    }
}

public class Problem1 {

    // Bubble Sort: Sorts transactions by fee in ascending order
    public static void bubbleSortByFee(List<Transaction> transactions) {
        int n = transactions.size();
        int passes = 0;
        int swaps = 0;
        boolean swapped;

        for (int i = 0; i < n - 1; i++) {
            swapped = false;
            passes++;
            for (int j = 0; j < n - i - 1; j++) {
                if (transactions.get(j).fee > transactions.get(j + 1).fee) {
                    // Swap
                    Transaction temp = transactions.get(j);
                    transactions.set(j, transactions.get(j + 1));
                    transactions.set(j + 1, temp);
                    swapped = true;
                    swaps++;
                }
            }
            if (!swapped) break;
        }
        System.out.println("Bubble Sort passes: " + passes + ", swaps: " + swaps);
    }

    // Insertion Sort: Sorts by fee, then by timestamp
    public static void insertionSortByFeeAndTimestamp(List<Transaction> transactions) {
        int n = transactions.size();
        for (int i = 1; i < n; i++) {
            Transaction key = transactions.get(i);
            int j = i - 1;

            // Compare primarily by fee, secondarily by timestamp
            // For stability, if fees are equal, preserve order (or compare timestamps if required)
            // Assuming string comparison for timestamp "HH:mm" works for chronological order
            while (j >= 0 && (transactions.get(j).fee > key.fee || 
                 (transactions.get(j).fee == key.fee && transactions.get(j).timestamp.compareTo(key.timestamp) > 0))) {
                transactions.set(j + 1, transactions.get(j));
                j = j - 1;
            }
            transactions.set(j + 1, key);
        }
    }

    // Flag high-fee outliers (> $50)
    public static void flagOutliers(List<Transaction> transactions) {
        System.out.print("High-fee outliers: ");
        boolean found = false;
        for (Transaction t : transactions) {
            if (t.fee > 50.0) {
                System.out.print(t.id + " ");
                found = true;
            }
        }
        if (!found) {
            System.out.print("none");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        List<Transaction> transactions1 = new ArrayList<>();
        transactions1.add(new Transaction("id1", 10.5, "10:00"));
        transactions1.add(new Transaction("id2", 25.0, "09:30"));
        transactions1.add(new Transaction("id3", 5.0, "10:15"));
        transactions1.add(new Transaction("id4", 55.0, "11:00"));

        // Copy for sorting
        List<Transaction> clone1 = new ArrayList<>(transactions1);
        List<Transaction> clone2 = new ArrayList<>(transactions1);

        System.out.println("Original: " + transactions1);
        
        bubbleSortByFee(clone1);
        System.out.println("BubbleSort (fees): " + clone1);

        insertionSortByFeeAndTimestamp(clone2);
        System.out.println("InsertionSort (fee+ts): " + clone2);

        flagOutliers(transactions1);
    }
}