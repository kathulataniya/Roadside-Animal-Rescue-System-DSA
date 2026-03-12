import java.util.*;

public class RoadsideAnimalRescueSystem {

    // CO2 – Sorting (Bubble Sort)
    public static void bubbleSort(String[] arr) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (arr[j].compareTo(arr[j + 1]) > 0) {
                    String temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
    }

    // CO2 – Searching (Linear Search)
    public static int linearSearch(String[] arr, String key) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i].equalsIgnoreCase(key)) {
                return i;
            }
        }
        return -1;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("===== Roadside Animal Rescue System =====");

        System.out.print("Enter Username: ");
        String username = sc.nextLine();

        System.out.println("\nWelcome " + username);

        // CO3 – List
        ArrayList<String> images = new ArrayList<>();
        images.add("cow.png");
        images.add("rabbit.png");
        images.add("dog.png");
        images.add("birds.png");
        images.add("cat.png");

        System.out.println("\nImage Slider:");
        for (String img : images) {
            System.out.println("Showing Image: " + img);
        }

        // Animal Selection
        System.out.println("\nSelect Animal:");
        System.out.println("1. Dog");
        System.out.println("2. Cat");
        System.out.println("3. Others");

        int choice = Integer.parseInt(sc.nextLine());
        String animal;

        if (choice == 1)
            animal = "Dog";
        else if (choice == 2)
            animal = "Cat";
        else
            animal = "Other Animal";

        System.out.println("Selected Animal: " + animal);

        // Location Input
        System.out.print("\nEnter Location: ");
        String location = sc.nextLine();

        System.out.println("Location Recorded: " + location);

        // CO4 – Queue (Rescue Requests)
        Queue<String> rescueQueue = new LinkedList<>();
        rescueQueue.add(username + " reported " + animal + " at " + location);

        System.out.println("\nRescue Request Added to Queue");

        // Veterinary Clinics
        String[] vets = {
                "City Animal Hospital",
                "Green Cross Veterinary Clinic",
                "Pet Care Veterinary Center",
                "Animal Life Veterinary Hospital"
        };

        // CO2 – Sorting
        bubbleSort(vets);

        System.out.println("\nNearby Veterinary Clinics:");
        for (int i = 0; i < vets.length; i++) {
            System.out.println((i + 1) + ". " + vets[i]);
        }

        // CO2 – Searching
        System.out.print("\nSearch Veterinary Clinic: ");
        String searchVet = sc.nextLine();

        int result = linearSearch(vets, searchVet);

        if (result != -1) {
            System.out.println("Vet Found: " + vets[result]);
        }

        // CO5 – HashMap (Store Rescue Reports)
        HashMap<String, String> report = new HashMap<>();
        report.put("User", username);
        report.put("Animal", animal);
        report.put("Location", location);
        report.put("Status", "Report Submitted");

        System.out.println("\nRescue Report:");
        for (Map.Entry<String, String> entry : report.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue());
        }

        // CO4 – Stack (History of reports)
        Stack<String> reportHistory = new Stack<>();
        reportHistory.push("Report by " + username + " for " + animal);

        System.out.println("\nReport History (Stack):");
        while (!reportHistory.isEmpty()) {
            System.out.println(reportHistory.pop());
        }

        // CO5 – Priority Queue (Emergency priority)
        PriorityQueue<String> emergencyQueue = new PriorityQueue<>();
        emergencyQueue.add("Dog Injury");
        emergencyQueue.add("Cat Injury");
        emergencyQueue.add("Bird Injury");

        System.out.println("\nEmergency Priority Queue:");
        while (!emergencyQueue.isEmpty()) {
            System.out.println(emergencyQueue.poll());
        }

        // About Section
        System.out.println("\nAbout Us:");
        System.out.println("Roadside Animal Rescue System helps people rescue injured animals");
        System.out.println("by connecting them with nearby veterinary hospitals.");

        sc.close();
    }
}
