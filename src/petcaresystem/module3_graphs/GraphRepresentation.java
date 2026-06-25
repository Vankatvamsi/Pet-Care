package petcaresystem.module3_graphs;

import java.util.*;

public class GraphRepresentation {

	public void displayClinicNetwork() {

	    String[] clinics = {
	            "Clinic A",
	            "Clinic B",
	            "Clinic C",
	            "Clinic D"
	    };

	    int vertices = 4;

	    ArrayList<ArrayList<Integer>> graph =
	            new ArrayList<>();

	    for (int i = 0; i < vertices; i++) {
	        graph.add(new ArrayList<>());
	    }

	    graph.get(0).add(1);
	    graph.get(1).add(0);

	    graph.get(0).add(2);
	    graph.get(2).add(0);

	    graph.get(1).add(3);
	    graph.get(3).add(1);

	    System.out.println("Clinic Network:");

	    for (int i = 0; i < vertices; i++) {

	        System.out.print(clinics[i] + " -> ");

	        for (int j : graph.get(i)) {
	            System.out.print(clinics[j] + " ");
	        }

	        System.out.println();
	    }
	}
}