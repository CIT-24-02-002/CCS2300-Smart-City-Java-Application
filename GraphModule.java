import java.util.*;

class GraphModule {

    private Map<String, List<String>> graph = new HashMap<>();
    private BST tree = new BST();
    private Scanner sc = new Scanner(System.in);

    public void menu() {
        while (true) {
            System.out.println("\n--- Smart City Route Planner ---");
            System.out.println("1. Add Location");
            System.out.println("2. Remove Location");
            System.out.println("3. Add Road");
            System.out.println("4. Remove Road");
            System.out.println("5. Display Connections");
            System.out.println("6. BFS Traversal");
            System.out.println("7. Back");
            System.out.print("Choose: ");

            int ch = getInt();
            sc.nextLine();

            switch (ch) {
                case 1: addLocationLoop(); break;
                case 2: removeLocationLoop(); break;
                case 3: addRoadLoop(); break;
                case 4: removeRoadLoop(); break;
                case 5: displayGraph(); break;
                case 6: bfsLoop(); break;
                case 7: return;
                default: System.out.println("Invalid choice!");
            }
        }
    }

    // ADD LOCATION LOOP
    private void addLocationLoop() {
        while (true) {
            System.out.print("Enter location (BACK to stop): ");
            String loc = sc.nextLine();

            if (loc.equalsIgnoreCase("BACK")) return;

            tree.insert(loc);
            graph.putIfAbsent(loc, new ArrayList<>());
            System.out.println("Location added.");
        }
    }

    // REMOVE LOCATION LOOP
    private void removeLocationLoop() {
        while (true) {
            System.out.print("Enter location to remove (BACK to stop): ");
            String loc = sc.nextLine();

            if (loc.equalsIgnoreCase("BACK")) return;

            tree.delete(loc);
            graph.remove(loc);
            for (List<String> list : graph.values())
                list.remove(loc);

            System.out.println("Location removed.");
        }
    }

    // ADD ROAD LOOP
    private void addRoadLoop() {
        while (true) {
            System.out.print("From (BACK to stop): ");
            String from = sc.nextLine();
            if (from.equalsIgnoreCase("BACK")) return;

            System.out.print("To: ");
            String to = sc.nextLine();

            if (graph.containsKey(from) && graph.containsKey(to)) {
                graph.get(from).add(to);
                graph.get(to).add(from);
                System.out.println("Road added.");
            } else {
                System.out.println("Invalid locations.");
            }
        }
    }

    // REMOVE ROAD LOOP
    private void removeRoadLoop() {
        while (true) {
            System.out.print("From (BACK to stop): ");
            String from = sc.nextLine();
            if (from.equalsIgnoreCase("BACK")) return;

            System.out.print("To: ");
            String to = sc.nextLine();

            if (graph.containsKey(from) && graph.containsKey(to)) {
                graph.get(from).remove(to);
                graph.get(to).remove(from);
                System.out.println("Road removed.");
            } else {
                System.out.println("Invalid locations.");
            }
        }
    }

    private void displayGraph() {
        if (graph.isEmpty()) {
            System.out.println("No locations available.");
            return;
        }
        for (String key : graph.keySet())
            System.out.println(key + " -> " + graph.get(key));
    }

    // BFS LOOP
    private void bfsLoop() {
        while (true) {
            System.out.print("Start location (BACK to stop): ");
            String start = sc.nextLine();
            if (start.equalsIgnoreCase("BACK")) return;

            bfs(start);
        }
    }

    private void bfs(String start) {
        if (!graph.containsKey(start)) {
            System.out.println("Location not found.");
            return;
        }

        Queue<String> queue = new LinkedList<>();
        Set<String> visited = new HashSet<>();

        queue.add(start);
        visited.add(start);

        System.out.print("Traversal: ");
        while (!queue.isEmpty()) {
            String node = queue.poll();
            System.out.print(node + " ");

            for (String n : graph.get(node)) {
                if (!visited.contains(n)) {
                    visited.add(n);
                    queue.add(n);
                }
            }
        }
        System.out.println();
    }

    private int getInt() {
        while (!sc.hasNextInt()) {
            System.out.print("Enter valid number: ");
            sc.next();
        }
        return sc.nextInt();
    }

    // ===== BST =====
    class BST {
        class Node {
            String data;
            Node left, right;
            Node(String d) { data = d; }
        }
        Node root;

        void insert(String d) { root = insertRec(root, d); }
        Node insertRec(Node r, String d) {
            if (r == null) return new Node(d);
            if (d.compareTo(r.data) < 0) r.left = insertRec(r.left, d);
            else r.right = insertRec(r.right, d);
            return r;
        }

        void delete(String d) { root = deleteRec(root, d); }
        Node deleteRec(Node r, String d) {
            if (r == null) return null;
            if (d.compareTo(r.data) < 0) r.left = deleteRec(r.left, d);
            else if (d.compareTo(r.data) > 0) r.right = deleteRec(r.right, d);
            else {
                if (r.left == null) return r.right;
                if (r.right == null) return r.left;
                r.data = min(r.right);
                r.right = deleteRec(r.right, r.data);
            }
            return r;
        }

        String min(Node r) {
            while (r.left != null) r = r.left;
            return r.data;
        }
    }
}