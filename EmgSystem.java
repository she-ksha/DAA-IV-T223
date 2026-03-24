import java.util.PriorityQueue;
import java.util.Scanner;

public class EmgSystem {
    
    static int setPriority(String type) {
        if(type.equalsIgnoreCase("Injury") || type.equalsIgnoreCase("Accident")) return 5;
        else if(type.equalsIgnoreCase("Fire")) return 4;
        else if(type.equalsIgnoreCase("Riot")) return 3;
        else if(type.equalsIgnoreCase("Robbery")) return 2;
        else return 1; 
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Citygraphh.loadGraph();
        PriorityQueue<EmgReq> pq = new PriorityQueue<>((a, b) -> b.priority - a.priority);

        System.out.print("Are there any traffic jams to report? : ");
        String trafficResp = sc.nextLine();
        while (trafficResp.equalsIgnoreCase("yes")) {
            System.out.print("Enter Road Start Node, End Node, and Delay amount: ");
            int u = sc.nextInt();
            int v = sc.nextInt();
            int delay = sc.nextInt();
            sc.nextLine(); 
            
            TrafficSim.applyTraffic(u, v, delay);
            
            System.out.print("Report another traffic jam?: ");
            trafficResp = sc.nextLine();
        }

        System.out.print("Enter number of emergencies: ");
        int n = sc.nextInt();
        sc.nextLine(); 

        for(int i = 0; i < n; i++) {
            System.out.println("\n Emergency " + (i+1) + " Details ");
            
            System.out.print("Location Node: ");
            int loc = sc.nextInt();
            sc.nextLine(); 

            System.out.print("Enter Your Emergency: ");
            String type = sc.nextLine();

            int priority = setPriority(type);
            pq.add(new EmgReq(loc, priority, type));
        }

        while(!pq.isEmpty()) {
            EmgReq obj = pq.poll();
            System.out.println("\nHandling [" + obj.type.toUpperCase() + "] at Location " + obj.location + " (Priority Level: " + obj.priority + ")");
            
            NearestSer.findNearestService(obj.location, obj.type);
        }

        sc.close();
    }
}