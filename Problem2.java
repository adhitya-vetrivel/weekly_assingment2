import java.util.Arrays;

class Client {
    String id;
    int riskScore;
    double accountBalance;

    public Client(String id, int riskScore, double accountBalance) {
        this.id = id;
        this.riskScore = riskScore;
        this.accountBalance = accountBalance;
    }

    @Override
    public String toString() {
        return id + ":" + riskScore;
    }
}

public class Problem2 {

    public static void bubbleSortAscending(Client[] clients) {
        int n = clients.length;
        int swaps = 0;
        for (int i = 0; i < n - 1; i++) {
            boolean swapped = false;
            for (int j = 0; j < n - i - 1; j++) {
                if (clients[j].riskScore > clients[j + 1].riskScore) {
                    Client temp = clients[j];
                    clients[j] = clients[j + 1];
                    clients[j + 1] = temp;
                    swapped = true;
                    swaps++;
                }
            }
            if (!swapped) break;
        }
        System.out.println("Bubble (asc): " + Arrays.toString(clients) + " // Swaps: " + swaps);
    }

    public static void insertionSortDescendingAndBalance(Client[] clients) {
        int n = clients.length;
        for (int i = 1; i < n; i++) {
            Client key = clients[i];
            int j = i - 1;
            while (j >= 0 && (clients[j].riskScore < key.riskScore ||
                    (clients[j].riskScore == key.riskScore && clients[j].accountBalance < key.accountBalance))) {
                clients[j + 1] = clients[j];
                j = j - 1;
            }
            clients[j + 1] = key;
        }
        System.out.println("Insertion (desc): " + Arrays.toString(clients));
    }

    public static void identifyTopHighestRisk(Client[] clients, int topN) {
        System.out.print("Top " + Math.min(topN, clients.length) + " risks: ");
        for (int i = 0; i < Math.min(topN, clients.length); i++) {
            System.out.print(clients[i].id + "(" + clients[i].riskScore + ") ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        Client[] clients = {
            new Client("C", 80, 5000),
            new Client("A", 20, 10000),
            new Client("B", 50, 7500)
        };

        Client[] bubbleClients = Arrays.copyOf(clients, clients.length);
        bubbleSortAscending(bubbleClients);

        Client[] insertionClients = Arrays.copyOf(clients, clients.length);
        insertionSortDescendingAndBalance(insertionClients);

        // Insertion sort already sorted descending by risk score, so top N are at the start
        identifyTopHighestRisk(insertionClients, 3);
    }
}