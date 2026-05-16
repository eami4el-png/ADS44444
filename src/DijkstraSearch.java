import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.Set;

public class DijkstraSearch<V> extends Search<V> {
    private Map<Vertex<V>, Double> distTo;
    private Set<Vertex<V>> visited;

    public DijkstraSearch(WeightedGraph<V> graph, Vertex<V> source) {
        super(source);
        this.distTo = new HashMap<>();
        this.visited = new HashSet<>();

        // Initialize all distances to infinity
        for (Vertex<V> v : graph.getMap().keySet()) {
            distTo.put(v, Double.MAX_VALUE);
        }
        distTo.put(source, 0.0);

        dijkstra(graph, source);
    }

    private void dijkstra(WeightedGraph<V> graph, Vertex<V> start) {
        // Min-heap priority queue ordered by distance
        PriorityQueue<Vertex<V>> pq = new PriorityQueue<>(
                Comparator.comparingDouble(v -> distTo.getOrDefault(v, Double.MAX_VALUE))
        );
        pq.add(start);

        while (!pq.isEmpty()) {
            Vertex<V> current = pq.poll();

            if (visited.contains(current)) continue;
            visited.add(current);

            // Relax edges using adjacentVertices stored in the Vertex itself
            for (Map.Entry<Vertex<V>, Double> entry : current.getAdjacentVertices().entrySet()) {
                Vertex<V> neighbor = entry.getKey();
                double weight = entry.getValue();

                if (!visited.contains(neighbor)) {
                    double newDist = distTo.getOrDefault(current, Double.MAX_VALUE) + weight;
                    if (newDist < distTo.getOrDefault(neighbor, Double.MAX_VALUE)) {
                        distTo.put(neighbor, newDist);
                        edgeTo.put(neighbor, current);
                        pq.add(neighbor);
                    }
                }
            }
        }
    }

    public double getDistanceTo(Vertex<V> vertex) {
        return distTo.getOrDefault(vertex, Double.MAX_VALUE);
    }
}