import java.util.*;

public class Main {

    public static void main(String[] args) {

    }


    public static void testBracketCounter() {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        System.out.println(BracketCounter.count(n));
    }

    public static void testCountOfDigits() {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        System.out.println(SumOfDigits.getCount(GetFactorial.factorial(n)));
    }

    public static void testGraph() {
        Scanner sc = new Scanner(System.in);


        int t = sc.nextInt();

        while (t-- > 0) {

            int n = sc.nextInt();
            sc.nextLine();

            Graph graph = new Graph(n);
            Map<String, Integer> map = new HashMap<>();

            for (int i = 0; i < n; i++) {
                String city = sc.nextLine();
                map.put(city, i);

                int p = sc.nextInt();

                for (int j = 0; j < p; j++) {
                    int to = sc.nextInt() - 1;
                    int cost = sc.nextInt();

                    graph.addEdge(i, to, cost);
                }
                sc.nextLine();
            }

            int r = sc.nextInt();
            sc.nextLine();

            for (int i = 0; i < r; i++) {
                String[] parts = sc.nextLine().split(" ");

                int start = map.get(parts[0]);
                int end = map.get(parts[1]);

                System.out.println(graph.dijkstra(start, end));
            }
        }

        sc.close();
    }
}