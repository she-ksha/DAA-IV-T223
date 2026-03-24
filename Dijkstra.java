import java.util.*;
public class Dijkstra extends Citygraphh {           //USING DIJKSTRA FINDS SHORTEST PATH

    static class Result {
        int[] dist;
        int[] parent;

        Result(int[] dist, int[] parent) {
            this.dist = dist;
            this.parent = parent;                
        }
    }

    static class Duo {
    int node;
    int distance;

    Duo(int distance, int node) {
        this.node = node;
        this.distance = distance;
    }
}

    static Result dk(int V,ArrayList<ArrayList<Pair>> adjList,int S){
        PriorityQueue<Duo> pq= new PriorityQueue<Duo>((x,y)->x.distance-y.distance);
        int dist[]=new int[V+1];
        int parent[]=new int[V+1];
        for(int i=1;i<=V;i++)
                dist[i]=(int)(1e9);
        for(int i=1;i<=V;i++)
                parent[i]=(int)(1e9);
            

        dist[S]=0;
        pq.add(new Duo(0,S));
        while(pq.size()!=0){
            Duo current = pq.poll();
            int d = current.distance;
            int u = current.node;

            if (d > dist[u]) continue;

            for (Pair neighbor : adjList.get(u)) {
                if (dist[u] + neighbor.weight < dist[neighbor.node]) {
                    dist[neighbor.node] = dist[u] + neighbor.weight;
                    pq.add(new Duo(dist[neighbor.node], neighbor.node));
                    parent[neighbor.node] = u;             // //RECORDS PREVIOUS NODE INCASE OF TRAFFIC
                }
            }
        }
        return new Result(dist,parent);
    }

public static void main(String[] args){
    Scanner sc=new Scanner(System.in);
    loadGraph();
        System.out.println("Enter Source Node: ");
        int S=sc.nextInt();
            sc.close();
        Result obj=dk(location,adj,S);
        for(int i=0;i<obj.dist.length;i++)
                System.out.println(i+"     "+obj.dist[i]+" ");


        for(int i=0;i<obj.parent.length;i++)
                System.out.println(i+"     "+obj.parent[i]+" ");

        sc.close();

}
}
