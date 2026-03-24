public class NearestSer extends Citygraphh {

    public static void findNearestService(int eventLocation, String emrgncy) {
        if (adj == null || adj.isEmpty()) {
            loadGraph(); 
        }

       Dijkstra.Result result = Dijkstra.dk(location, adj, eventLocation);

        
        int targetNode = -1;
        String serviceName = "";

        if (emrgncy.equalsIgnoreCase("Injury") || emrgncy.equalsIgnoreCase("Accident")) {
            targetNode = 1; // City Hospital
            serviceName = "City Hospital";
        } else if (emrgncy.equalsIgnoreCase("Fire")) {
            targetNode = 2; // Central Fire Station
            serviceName = "Central Fire Station";
        } else if (emrgncy.equalsIgnoreCase("Riot") || emrgncy.equalsIgnoreCase("Robbery")) {
            targetNode = 3; // Police Headquarters
            serviceName = "Police Headquarters";
        }

        
        if (targetNode != -1) {
            int dist = result.dist[targetNode];
            if (dist == Integer.MAX_VALUE) {
                System.out.println("   [ALERT] No reachable route to " + serviceName + "!");
            } else {
                System.out.println("   [DISPATCH] " + serviceName + " dispatched. Distance: " + dist + " units to Location " + eventLocation);
            }
        } else {
            System.out.println("   [ERROR] Unknown emergency type: " + emrgncy + ". Cannot dispatch a specific service.");
        }
    }
}