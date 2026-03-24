public class TrafficSim extends Citygraphh {
    
    public static void applyTraffic(int u, int v, int delay) {
        if (adj == null || adj.isEmpty()) return;

        boolean roadFound = false;
        
        // Because roads go both ways (undirected graph), we update both u->v and v->u
        for (Pair p : adj.get(u)) {
            if (p.node == v) { 
                p.weight += delay; 
                roadFound = true; 
            }
        }
        for (Pair p : adj.get(v)) {
            if (p.node == u) { 
                p.weight += delay; 
            }
        }

        if (roadFound) {
            System.out.println("[TRAFFIC ALERT] Road (" + u + " <-> " + v + ") is congested! Delay increased by " + delay + " units.");
        } else {
            System.out.println("[ERROR] No direct road exists between Node " + u + " and Node " + v);
        }
    }
}