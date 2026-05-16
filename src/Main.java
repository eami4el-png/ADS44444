import java.util.List;

class Main {
    static void main(String[] args) {
        // Create vertices
        Vertex<String> almaty    = new Vertex<>("Almaty");
        Vertex<String> astana    = new Vertex<>("Astana");
        Vertex<String> shymkent  = new Vertex<>("Shymkent");
        Vertex<String> atyrau    = new Vertex<>("Atyrau");
        Vertex<String> karaganda = new Vertex<>("Karaganda");
        Vertex<String> aktobe    = new Vertex<>("Aktobe");

        // Build undirected weighted graph
        WeightedGraph<String> graph = new WeightedGraph<>(false);
        graph.addEdge(almaty,    astana,    1200.0);
        graph.addEdge(almaty,    shymkent,  700.0);
        graph.addEdge(shymkent,  atyrau,    1400.0);
        graph.addEdge(shymkent,  karaganda, 900.0);
        graph.addEdge(astana,    karaganda, 200.0);
        graph.addEdge(astana,    aktobe,    900.0);
        graph.addEdge(atyrau,    aktobe,    600.0);

        System.out.println("=== BFS from Almaty ===");
        BreadthFirstSearch<String> bfs = new BreadthFirstSearch<>(graph, almaty);
        printPath(bfs, almaty, aktobe);
        printPath(bfs, almaty, karaganda);

        System.out.println("\n=== Dijkstra from Almaty ===");
        DijkstraSearch<String> dijkstra = new DijkstraSearch<>(graph, almaty);
        printPath(dijkstra, almaty, aktobe);
        printPath(dijkstra, almaty, karaganda);

        System.out.println("\nDistance Almaty -> Aktobe:    " + dijkstra.getDistanceTo(aktobe)    + " km");
        System.out.println("Distance Almaty -> Karaganda: " + dijkstra.getDistanceTo(karaganda) + " km");
    }

    private static <V> void printPath(Search<V> search, Vertex<V> from, Vertex<V> to) {
        List<Vertex<V>> path = search.pathTo(to);
        if (path == null) {
            System.out.println("No path from " + from + " to " + to);
            return;
        }
        System.out.print("Path from " + from.getData() + " to " + to.getData() + ": ");
        for (int i = 0; i < path.size(); i++) {
            System.out.print(path.get(i).getData());
            if (i < path.size() - 1) System.out.print(" -> ");
        }
        System.out.println();
    }
}