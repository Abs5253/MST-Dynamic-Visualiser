package com.example.prj;

import java.util.ArrayList;
import javafx.util.Pair;

public class Prim {

    //public Prim(MyGraph myGraph) {//No need for constructor as it is static}

    //Expands the Tree by selecting the next vertex to add to the tree, which is, the one with the lowest weight
    //Updates the graph (given in the parameter)
    public static void expandTree(MyGraph graph) {
        ArrayList<Pair<Edge, Vertex>> availableEdges = findAvailableEdges(graph);

        if(!availableEdges.isEmpty()) {
            Pair<Edge, Vertex> bestOption = availableEdges.get(0);

            for(Pair<Edge, Vertex> stepOption : availableEdges) {
                if(stepOption.getKey().getWeight() < bestOption.getKey().getWeight()) {
                    bestOption = stepOption;
                }
            }

            graph.visitVertex(bestOption.getKey(), bestOption.getValue());
        }

        //return graph;
    }

    //Computes all the possible edges which could be visited next - does not actually visit anything here
    public static ArrayList<Pair<Edge, Vertex>> findAvailableEdges(MyGraph graph) {
        ArrayList<Pair<Edge, Vertex>> availableEdges = new ArrayList<>();

        for(Vertex visitedVertex : graph.getVisitedVertices()) {
            for(Edge possibleEdge : visitedVertex.getEdges()) {

                Vertex connectingVertex = possibleEdge.getConnectedVertices()[0];
                if(connectingVertex == visitedVertex) connectingVertex = possibleEdge.getConnectedVertices()[1];

                if(!graph.getVisitedVertices().contains(connectingVertex)) {//if the vertex does not already exist in the graph
                    availableEdges.add(new Pair<>(possibleEdge, connectingVertex));
                }
            }
        }

        graph.setAvailableEdges(availableEdges);
        return availableEdges;
    }

}

