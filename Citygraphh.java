import java.util.*;
import java.io.*;
public class Citygraphh {                                       //BUILDS CITY GRAPH ADJACENCY LIST

    static ArrayList<ArrayList<Pair>> adj=new ArrayList<> ();
    static int location=0,road=0;
    static class Pair{
        int node;
        int weight;
        Pair(int node,int weight){
            this.node=node;
            this.weight=weight;
        }
    }

    public static void loadGraph() {
    try {
        Scanner sc = new Scanner(new File("City.txt"));
        location = sc.nextInt();
        road = sc.nextInt();
        adj = new ArrayList<>(); // Reset
        for (int i = 0; i <= location; i++) {
            adj.add(new ArrayList<>());
        }
        for (int i = 0; i < road; i++) {
            int u = sc.nextInt();
            int v = sc.nextInt();
            int w = sc.nextInt();
            adj.get(u).add(new Pair(v, w));
            adj.get(v).add(new Pair(u, w));
        }
        sc.close();
    } catch (Exception e) {
        System.out.println("Error loading graph: " + e.getMessage());
    }
}
    public static void main(String args[]){
   
       
    
        int u,v,w;//source and destination, and weight
        Scanner sc=null;

        try{
            sc=new Scanner(new File("City.txt"));
            location = sc.nextInt();
            road = sc.nextInt();
            for(int i=0;i<=location;i++){
                adj.add(new ArrayList<>());
            }
            for(int i=0;i<road;i++){
                u = sc.nextInt();
                v = sc.nextInt();
                w = sc.nextInt();

                adj.get(u).add(new Pair(v,w));
                adj.get(v).add(new Pair(u,w));
            }  
        }  

            catch(FileNotFoundException e){
                System.out.println("ERROR:File Not Found");
            }
            catch (Exception e) {
            System.out.println("Error while reading file: " + e.getMessage());
            }
             finally {
            if(sc != null){
                sc.close();
                System.out.println("File closed.");
                }
            }
            String[] locationNames = {
            "", 
            "City Hospital",            // 1
            "Central Fire Station",     // 2
            "Police Headquarters",      // 3
            "Main Market",              // 4
            "Greenfield School",        // 5
            "Residential Area A",       // 6
            "Residential Area B",       // 7
            "City Mall",                // 8
            "Bus Terminal",             // 9
            "Metro Station",            // 10
            "Industrial Zone",          // 11
            "National University",      // 12
            "IT Tech Park",             // 13
            "International Airport",    // 14
            "Highway Junction"
            };
        System.out.println("Adjaceny List of City Graph: ");
       
        for(int i=1;i<=location;i++){
            System.out.print(locationNames [i]+" : ");
            for(Pair p: adj.get(i)){
                System.out.print("("+locationNames [p.node]+","+p.weight+") \t");
            }
            System.out.println();
        
    
    }
}
}