import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

public abstract class Search<V> {
    protected Map<Vertex<V>, Vertex<V>> edgeTo;  // vertex -> its parent in search tree
    protected Vertex<V> source;

    public Search(Vertex<V> source) {
        this.source = source;
        this.edgeTo = new HashMap<>();
    }

    public boolean hasPathTo(Vertex<V> vertex) {
        return edgeTo.containsKey(vertex) || vertex.equals(source);
    }

    public List<Vertex<V>> pathTo(Vertex<V> vertex) {
        if (!hasPathTo(vertex)) return null;

        LinkedList<Vertex<V>> path = new LinkedList<>();
        for (Vertex<V> v = vertex; !v.equals(source); v = edgeTo.get(v)) {
            path.addFirst(v);
        }
        path.addFirst(source);
        return path;
    }
}