import java.util.*;

class Passenger {
    int id;
    String name;
    int priority;
    int seat;

    Passenger(int id, String name, int priority, int seat) {
        this.id = id;
        this.name = name;
        this.priority = priority;
        this.seat = seat;
    }

    @Override
    public String toString() {
        return "ID: " + id + ", Name: " + name + 
               ", Priority: " + priority + ", Seat: " + seat;
    }
}

public class AirlineReservation {

    // Merge Sort based on priority (higher priority first)
    public static void mergeSort(Passenger[] arr, int left, int right) {
        if (left < right) {
            int mid = (left + right) / 2;

            mergeSort(arr, left, mid);
            mergeSort(arr, mid + 1, right);

            merge(arr, left, mid, right);
        }
    }

    public static void merge(Passenger[] arr, int left, int mid, int right) {
        int n1 = mid - left + 1;
        int n2 = right - mid;

        Passenger[] L = new Passenger[n1];
        Passenger[] R = new Passenger[n2];

        for (int i = 0; i < n1; i++)
            L[i] = arr[left + i];
        for (int j = 0; j < n2; j++)
            R[j] = arr[mid + 1 + j];

        int i = 0, j = 0, k = left;

        // Sort by priority (descending)
        while (i < n1 && j < n2) {
            if (L[i].priority >= R[j].priority) {
                arr[k] = L[i];
                i++;
            } else {
                arr[k] = R[j];
                j++;
            }
            k++;
        }

        while (i < n1) {
            arr[k] = L[i];
            i++;
            k++;
        }

        while (j < n2) {
            arr[k] = R[j];
            j++;
            k++;
        }
    }

    // Binary Search for seat number
    public static int binarySearch(Passenger[] arr, int seat) {
        int left = 0, right = arr.length - 1;

        while (left <= right) {
            int mid = (left + right) / 2;

            if (arr[mid].seat == seat)
                return mid;
            else if (arr[mid].seat < seat)
                left = mid + 1;
            else
                right = mid - 1;
        }
        return -1;
    }

    public static void main(String[] args) {

        Passenger[] passengers = {
            new Passenger(1, "hema", 2, 12),
            new Passenger(2, "Ravi", 5, 5),
            new Passenger(3, "Kiran", 3, 20),
            new Passenger(4, "Meena", 4, 8)
        };

        System.out.println("Before Sorting:");
        for (Passenger p : passengers)
            System.out.println(p);

        // Sort by priority
        mergeSort(passengers, 0, passengers.length - 1);

        System.out.println("\nAfter Sorting by Priority:");
        for (Passenger p : passengers)
            System.out.println(p);

        // Sort by seat for binary search
        Arrays.sort(passengers, Comparator.comparingInt(p -> p.seat));

        int seatToSearch = 8;
        int result = binarySearch(passengers, seatToSearch);

        System.out.println("\nSearching for seat " + seatToSearch + ":");
        if (result != -1)
            System.out.println("Seat found: " + passengers[result]);
        else
            System.out.println("Seat not found");
    }
}