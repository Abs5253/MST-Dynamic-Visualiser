package com.example.prj;

public class Edge {

    private String id;
    private int weight;
    private Vertex[] vertices;

    public Edge(String id, int weight, Vertex[] vertices) {
        this.setId(id);
        this.setWeight(weight);
        this.vertices = vertices;
    }

    public Vertex[] getConnectedVertices() {
        return vertices;
    }

    public int getWeight() {
        return weight;
    }

    public void setWeight(int weight) {
        this.weight = weight;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }
}

