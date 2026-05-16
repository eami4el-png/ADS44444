import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class WeightedGraph<V> {
    private Map<Vertex<V>, List<Vertex<V>>> map;
    private boolean directed;

    public WeightedGraph(boolean directed) {
        this.map = new HashMap<>();
        this.directed = directed;
    }

    public void addVertex(Vertex<V> vertex) {
        map.put(vertex, new ArrayList<>());
    }

    public void addEdge(Vertex<V> source, Vertex<V> dest, double weight) {
        if (!map.containsKey(source)) addVertex(source);
        if (!map.containsKey(dest)) addVertex(dest);

        source.addAdjacentVertex(dest, weight);
        map.get(source).add(dest);

        if (!directed) {
            dest.addAdjacentVertex(source, weight);
            map.get(dest).add(source);
        }
    }

    public Map<Vertex<V>, List<Vertex<V>>> getMap() {
        return map;
    }

    public List<Vertex<V>> getNeighbors(Vertex<V> vertex) {
        return map.getOrDefault(vertex, new ArrayList<>());
    }
}