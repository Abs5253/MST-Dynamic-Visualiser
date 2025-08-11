package com.example.prj;

import java.util.ArrayList;

public class MyGraphGenerator {

    public static MyGraph generateGraph(int numNodes){
        ArrayList<Vertex> allVertices = new ArrayList<>();
        for(int i = 0; i < numNodes; i++) {
            Vertex createdVertex = new Vertex(new ArrayList<>(), ((Integer) i).toString());
            allVertices.add(createdVertex);
        }

        ArrayList<Edge> allEdges = new ArrayList<>();
        for(int i = 0; i < numNodes; i++) {
            Vertex subjectVertex = allVertices.get(i);
            for(int j = 0; j < numNodes; j++) {
                if(i != j) {
                    if(subjectVertex.getEdges().size() == 0 || Math.random() >= 0.8) {
                        String id = ((Integer) i).toString() + "000" + ((Integer) j).toString();
                        Edge insertEdge = new Edge(id, (int) (20 * Math.random()) + 1, new Vertex[2]);

                        //Check if there does not exist an edge from the other vertex to this
                        Vertex objectVertex = allVertices.get(j);
                        ArrayList<Edge> objectsEdges = objectVertex.getEdges();
                        boolean uniqueEdge = true;
                        for(Edge edge : objectsEdges) {
                            if(edge.getConnectedVertices()[1] == subjectVertex) uniqueEdge = false;
                        }
                        if(uniqueEdge) {
                            insertEdge.getConnectedVertices()[0] = subjectVertex;
                            insertEdge.getConnectedVertices()[1] = objectVertex;
                            subjectVertex.getEdges().add(insertEdge);
                            objectVertex.getEdges().add(insertEdge);
                            allEdges.add(insertEdge);
                        }
                    }
                }
            }

        }

        return new MyGraph(allVertices, allEdges);
    }
}
