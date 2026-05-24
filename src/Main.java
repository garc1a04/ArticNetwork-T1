import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

/*
1
2 4
0 100
0 300
0 600
150 750
*/

public class Main {
	 public static void main(String[] args) {
		 Scanner input = new Scanner(System.in);
		 int rep = input.nextInt();
		 
		 while(rep-- > 0) {
			 int satelites = input.nextInt();
			 int qtd_postos = input.nextInt();
			 
			 if (satelites >= qtd_postos) {
	                System.out.printf("%.2f\n", 0.00);
	                grafo(input, qtd_postos); 
	                continue; 
	            }

			 EdgeWeightedGraph graph = grafo(input,qtd_postos);
			 KruskalMST kruskal = new KruskalMST(graph);

			 int contador = 0;
			 for (Edge e : kruskal.edges()) {
				 if((qtd_postos - satelites) - 1 == contador) {
					 System.out.printf("%.2f\n",e.weight());
				 }

				 contador++;
			}

		 }
	 }
	 
	 public static EdgeWeightedGraph grafo(Scanner input, int qtd_postos) {
		 EdgeWeightedGraph graph = new EdgeWeightedGraph(qtd_postos);
		 ArrayList<ArrayList<Integer>> coords = new ArrayList<ArrayList<Integer>>(qtd_postos);
		 
		 for(int i = 0; i < qtd_postos; i++) {
			 ArrayList<Integer> aux = new ArrayList<Integer>();
			 aux.add(input.nextInt());
			 aux.add(input.nextInt());

			 for(int j = 0; j < coords.size(); j++) {
				 ArrayList<Integer> coord_aux = coords.get(j);
				 double peso = euclidiana(aux.get(0),aux.get(1),coord_aux.get(0),coord_aux.get(1));
				 Edge aresta = new Edge(i,j,peso);
				 graph.addEdge(aresta);
			 }
			 
			 coords.add(aux);
		 }
		 
		 return graph;
	 }
	 
	 public static double euclidiana(int x1, int y1, int x2, int y2) {
		 return Math.sqrt((x1 - x2) * (x1 - x2) + (y1 - y2) * (y1 - y2));
	 }
}

class KruskalMST {
    private Queue<Edge> mst = new LinkedList<Edge>();  

    public KruskalMST(EdgeWeightedGraph graph) {
        Edge[] edges = new Edge[graph.E()];
        int t = 0;
        for (Edge e: graph.edges()) {
            edges[t++] = e;
        }
        Arrays.sort(edges);
        
        UF uf = new UF(graph.V());
        
        for (int i = 0; i < graph.E() && mst.size() < graph.V() - 1; i++) {
            Edge e = edges[i];
            int v = e.either();
            int w = e.other(v);

            if (uf.find(v) != uf.find(w)) {
                uf.union(v, w);
                mst.add(e);
            }
        }
    }

    public Iterable<Edge> edges() {
        return mst;
    }
}

class UF {
    private int[] parent;
    private byte[] rank;

    public UF(int n) {
        parent = new int[n];
        rank = new byte[n];
        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }
    }

    public int find(int p) {
        while (p != parent[p]) {
            parent[p] = parent[parent[p]]; 
            p = parent[p];
        }
        return p;
    }

    public void union(int p, int q) {
        int rootP = find(p);
        int rootQ = find(q);
        
        if (rootP == rootQ) return;

        if      (rank[rootP] < rank[rootQ]) parent[rootP] = rootQ;
        else if (rank[rootP] > rank[rootQ]) parent[rootQ] = rootP;
        else {
            parent[rootQ] = rootP;
            rank[rootP]++;
        }
    }
}

class EdgeWeightedGraph {
    private final int V; 
    private int E;       
    
    private ArrayList<Edge> edges;
    
    public EdgeWeightedGraph(int V) {
        if (V < 0) throw new IllegalArgumentException("Number of vertices must be non-negative");
        this.V = V;
        this.E = 0;
        this.edges = new ArrayList<Edge>();
    }

    public int V() {
        return V;
    }

    public int E() {
        return E;
    }

    public void addEdge(Edge e) {
        edges.add(e);
        E++;
    }

    public Iterable<Edge> edges() {
        return edges;
    }
}

class Edge implements Comparable<Edge> {
    private final int v;
    private final int w;
    private final double weight;

    public Edge(int v, int w, double weight) {
        this.v = v;
        this.w = w;
        this.weight = weight;
    }

    public double weight() {
        return weight;
    }

    public int either() {
        return v;
    }

    public int other(int vertex) {
        if (vertex == v) return w;
        return v; 
    }

    @Override
    public int compareTo(Edge that) {
        return Double.compare(this.weight, that.weight);
    }
}