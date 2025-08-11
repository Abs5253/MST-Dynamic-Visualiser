package com.example.prj;

import javafx.util.Pair;
import java.util.ArrayList;

public class MyGraph {

    private ArrayList<Vertex> allVertices;
    private ArrayList<Vertex> visitedVertices;
    private ArrayList<Edge> allEdges;
    private ArrayList<Edge> usedEdges;
    private ArrayList<Pair<Edge, Vertex>> availableEdges;


    public MyGraph(ArrayList<Vertex> allVerticesToAdd, ArrayList<Edge> allEdgesToAdd) {
        this.setAllVertices(allVerticesToAdd);
        this.setAllEdges(allEdgesToAdd);
        visitedVertices = new ArrayList<>();
        usedEdges = new ArrayList<>();
        availableEdges = new ArrayList<>();
    }

    public MyGraph(MyGraph graphToCopy) {
        this.allVertices = new ArrayList<Vertex>(graphToCopy.getAllVertices());
        this.allEdges = new ArrayList<Edge>(graphToCopy.getAllEdges());
        this.visitedVertices = new ArrayList<>(graphToCopy.getVisitedVertices());
        this.usedEdges = new ArrayList<>(graphToCopy.getUsedEdges());
        this.availableEdges = new ArrayList<>(graphToCopy.getAvailableEdges());
    }


    public void visitVertex(Edge edgeToVisit, Vertex vertexToVisit) {
        if(edgeToVisit != null && !usedEdges.contains(edgeToVisit)) usedEdges.add(edgeToVisit);
        if(vertexToVisit != null && !visitedVertices.contains(vertexToVisit)) visitedVertices.add(vertexToVisit);
        availableEdges.clear();
    }

    public void setAvailableEdges(ArrayList<Pair<Edge, Vertex>> updatedAvailableEdges) {
        availableEdges = updatedAvailableEdges;
    }

    public ArrayList<Pair<Edge, Vertex>> getAvailableEdges() {return availableEdges;}

    public ArrayList<Edge> getAvailableEdgesOnlyEdges() {
        ArrayList<Edge> availableEdgesOnlyEdges = new ArrayList<>();
        for(Pair<Edge, Vertex> edgeVertexPair : availableEdges) {
            availableEdgesOnlyEdges.add(edgeVertexPair.getKey());
        }
        return availableEdgesOnlyEdges;
    }

    public ArrayList<Edge> getUnusedEdges() {
        ArrayList<Edge> allEdgesCopy = new ArrayList<>(allEdges);
        allEdgesCopy.removeAll(usedEdges);
        return allEdgesCopy;
    }

    public void startAtVertex(int index) {
        visitedVertices.add(allVertices.get(index));
    }

    public ArrayList<Edge> getAllEdges() {
        return allEdges;
    }

    private void setAllEdges(ArrayList<Edge> allEdges) {
        this.allEdges = allEdges;
    }

    public ArrayList<Edge> getUsedEdges() {
        return usedEdges;
    }

    public ArrayList<Vertex> getVisitedVertices() {
        return visitedVertices;
    }

    public ArrayList<Vertex> getAllVertices() {
        return allVertices;
    }

    private void setAllVertices(ArrayList<Vertex> allVertices) {
        this.allVertices = allVertices;
    }




    @Override
    public boolean equals(Object o) {
        if (o == this) return true;
        if (!(o instanceof MyGraph checkGraph)) return false;

        return this.allVertices.equals(checkGraph.getAllVertices()) && this.allEdges.equals(checkGraph.getAllEdges());
    }

    @Override
    public int hashCode() {
        int hash = 17*31;
        return hash + this.allVertices.hashCode() + this.allEdges.hashCode();
    }

}

