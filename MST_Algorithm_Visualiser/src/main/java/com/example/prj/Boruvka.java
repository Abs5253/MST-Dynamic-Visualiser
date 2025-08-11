package com.example.prj;

import javafx.util.Pair;
import java.util.ArrayList;

public class Boruvka {

    //public Boruvka() {//No need for constructor - Static methods only, no fields}

    //Expands the Tree by selecting the next vertex to add to the tree, which is, the one with the lowest weight
    //Updates the graph (given in the parameter)
    public static void expandTree(MyGraph graph) {
        ArrayList<Pair<Edge, Vertex>> availableEdges = graph.getAvailableEdges();

        if(!availableEdges.isEmpty()) {
            Pair<Edge, Vertex> bestOption = availableEdges.get(0);

            for(Pair<Edge, Vertex> stepOption : availableEdges) {
                if(stepOption.getKey().getWeight() < bestOption.getKey().getWeight()) {
                    bestOption = stepOption;
                }
            }

            graph.visitVertex(bestOption.getKey(), bestOption.getKey().getConnectedVertices()[0]);
            graph.visitVertex(bestOption.getKey(), bestOption.getKey().getConnectedVertices()[1]);

        }

        //return graph;
    }

    //Computes all the possible edges which could be visited next - does not actually visit anything here
    public static ArrayList<Pair<Edge, Vertex>> findAvailableEdges(MyGraph graph, ArrayList<Vertex> segment) {
        ArrayList<Pair<Edge, Vertex>> availableEdges = new ArrayList<>();

        for(Vertex segmentVertex : segment) {
            for(Edge possibleEdge : segmentVertex.getEdges()) {
                availableEdges.add(new Pair<>(possibleEdge, null));
            }
        }

        graph.setAvailableEdges(availableEdges);
        return availableEdges;
    }

    private static boolean checkForCycle(MyGraph myGraph, Edge edgeToCheck, Vertex currentVertex, ArrayList<Vertex> possibleCycle) {
        //currentVertex = edgeToCheck.getConnectedVertices()[0];

        if (possibleCycle.contains(currentVertex)) {
            return true;
        }
        else {
            //boolean cycleExists = false;
            possibleCycle.add(currentVertex);

            for (Edge connectedEdgeToCheck : currentVertex.getEdges()) {
                if (connectedEdgeToCheck == edgeToCheck) {//
                }
                else if (myGraph.getUsedEdges().contains(connectedEdgeToCheck)) {
                    if(currentVertex == connectedEdgeToCheck.getConnectedVertices()[0]) {
                        currentVertex = connectedEdgeToCheck.getConnectedVertices()[1];
                    } else {
                        currentVertex = connectedEdgeToCheck.getConnectedVertices()[0];
                    }
                    if(checkForCycle(myGraph, connectedEdgeToCheck, currentVertex, possibleCycle)) return true;
                }
                else {
                    //
                }
            }

            return false;
        }
    }


}
