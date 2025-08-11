package com.example.prj;

import java.util.ArrayList;
//import java.awt.Point;

public class Vertex {

    //private Pair<Integer, Integer> coordinates;
    private ArrayList<Edge> edges;
    private String id;

    public Vertex(ArrayList<Edge> edges, String id) {
        //this.setCoordinates(coordinates);
        this.setEdges(edges);
        this.setId(id);
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public ArrayList<Edge> getEdges() {
        return edges;
    }

    public void setEdges(ArrayList<Edge> edges) {
        this.edges = edges;
    }

//    public Pair<Integer, Integer> getCoordinates() {
//        return coordinates;
//    }

//    public void setCoordinates(Pair<Integer, Integer> newCoordinates) {
//        coordinates = newCoordinates;
//    }


}
