import java.util.*;

public class DijkstraAssignment {

    static class Node implements Comparable<Node> {
        String name;
        int distance;

        Node(String name, int distance) {
            this.name = name;
            this.distance = distance;
        }

        @Override
        public int compareTo(Node other) {
            return Integer.compare(this.distance, other.distance);
        }
    }

    public static void findShortestPath(Map<String, Map<String, Integer>> graph, String start, String end) {
        PriorityQueue<Node> pq = new PriorityQueue<>();
        Map<String, Integer> distances = new HashMap<>();
        Map<String, String> predecessors = new HashMap<>();

        for (String city : graph.keySet()) {
            distances.put(city, Integer.MAX_VALUE);
        }

        distances.put(start, 0);
        pq.add(new Node(start, 0));

        while (!pq.isEmpty()) {
            Node current = pq.poll();
            String u = current.name;

            if (u.equals(end)) break;

            if (graph.containsKey(u)) {
                for (var entry : graph.get(u).entrySet()) {
                    String v = entry.getKey();
                    int weight = entry.getValue();
                    int newDist = distances.get(u) + weight;

                    if (newDist < distances.getOrDefault(v, Integer.MAX_VALUE)) {
                        distances.put(v, newDist);
                        predecessors.put(v, u);
                        pq.add(new Node(v, newDist));
                    }
                }
            }
        }

        List<String> path = new ArrayList<>();
        for (String at = end; at != null; at = predecessors.get(at)) path.add(at);
        Collections.reverse(path);

        System.out.println("Shortest Route: " + String.join(" -> ", path));
        System.out.println("Total Distance: " + distances.get(end));
    }

    public static void main(String[] args) {
        Map<String, Map<String, Integer>> graph = new HashMap<>();


        graph.put("Edinburgh", Map.of("Stirling", 50, "Perth", 100)); // Пример: прямой путь в Перт длиннее
        graph.put("Stirling", Map.of("Perth", 40));
        graph.put("Perth", Map.of("Dundee", 60));
        graph.put("Dundee", new HashMap<>());

        findShortestPath(graph, "Edinburgh", "Dundee");
    }
}