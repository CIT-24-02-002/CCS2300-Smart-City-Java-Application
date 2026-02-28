import java.util.Scanner;

public class Main {

    static Scanner sc = new Scanner(System.in);
    static GraphModule graphModule = new GraphModule();
    static AlgorithmModule algoModule = new AlgorithmModule();

    public static void main(String[] args) {

        while (true) {
            System.out.println("\n===== SMART CITY SYSTEM =====");
            System.out.println("1. Smart City Route Planner");
            System.out.println("2. Data Sorter");
            System.out.println("3. Algorithm Performance Analyzer");
            System.out.println("4. Exit");
            System.out.print("Choose: ");

            int choice = getInt();

            switch (choice) {
                case 1: graphModule.menu(); break;
                case 2: algoModule.sortMenu(); break;
                case 3: algoModule.performanceMenu(); break;
                case 4: System.exit(0);
                default: System.out.println("Invalid choice!");
            }
        }
    }

    static int getInt() {
        while (!sc.hasNextInt()) {
            System.out.print("Enter valid number: ");
            sc.next();
        }
        return sc.nextInt();
    }
}