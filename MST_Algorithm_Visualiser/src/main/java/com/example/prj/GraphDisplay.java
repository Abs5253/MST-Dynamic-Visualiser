package com.example.prj;

import javafx.util.Pair;
import org.graphstream.graph.Graph;
import org.graphstream.graph.Node;
import org.graphstream.graph.implementations.SingleGraph;
import org.graphstream.ui.spriteManager.Sprite;
import org.graphstream.ui.spriteManager.SpriteManager;
import org.graphstream.ui.view.Viewer;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

public class GraphDisplay {

    MyGraph myGraph;
    Graph graphStreamGraph;
    String algoName;
    int displayNumber;
    int startNodeNum;

    //Mapping between Vertex or Edge from myGraph into GraphStream Graph - makes finding corresponding Node or Edge cleaner
    Map<String, Node> vertexNodeMap;
    Map<String, org.graphstream.graph.Edge> edgeEdgeMap;


    //Note: Random Start is on - can add functionality to start somewhere - change that in the compute method if necessary

    //Graph steps are precomputed when the Graph is created. This allows stepping back and forth, allowing it to be fast
    //NOTE: Actually, each instance of this should  only display prim or one or the other... Get enum field when creating graph, so I know who to calculate for...
    //So only 1 should be on, depending on the enum
    ArrayList<MyGraph> allSteps;
    int step;

    public GraphDisplay(MyGraph myGivenGraph, String algoName, int displayNumber, int startNodeNum) {
        myGraph = myGivenGraph;
        this.algoName = algoName;
        this.displayNumber = displayNumber;
        this.startNodeNum = startNodeNum;

        allSteps = computeAllSteps(myGraph, algoName);
        step = 0;
        //Compute Kruskal Steps
        //Compute any other algorithm steps

        //Field Maps populated in the buildGraph method
        graphStreamGraph = buildGraphStreamGraph(myGraph);
        //graphFirstStep(); //Doing this so starting node become green as it should display
    }

    public void displayGraph() {
        SpriteManager spriteManager = new SpriteManager(graphStreamGraph);
        Sprite s = spriteManager.addSprite("S1");
        s.setAttribute("label", "GRAPH: " + displayNumber + "    |    ALGORITHM: " + algoName);
        s.setAttribute("ui.style", "shape:circle;fill-color: white;size: 20px; text-alignment: center;");

        Viewer viewer = graphStreamGraph.display();

    }

    public boolean graphNextStep() {
        if(step < allSteps.size() - 1) {
            step++;
            graphSomeStep(step);
            return true;
        }
        else {
            return false;
        }
    }

    public void graphEndStep() {
        step = allSteps.size() - 1;
        graphSomeStep(step);
    }

    public void graphFirstStep() {
        step = 0;
        graphSomeStep(step);
    }

    public boolean graphPrevStep() {
        if(step - 1 >= 0) {
            step--;
            graphSomeStep(step);
            return true;
        }
        else {
            return false;
        }
    }

    private void graphSomeStep(int stepToRetrieve) {
        myGraph = allSteps.get(stepToRetrieve);

        for(Vertex vertex : myGraph.getAllVertices()) {
            if(myGraph.getVisitedVertices().contains(vertex)) {
                vertexNodeMap.get(vertex.getId()).setAttribute("ui.style", "shape:circle;fill-color: green;size: 90px; text-alignment: center;");
            } else {
                vertexNodeMap.get(vertex.getId()).setAttribute("ui.style", "shape:circle;fill-color: yellow;size: 90px; text-alignment: center;");
            }
        }

        for(Edge edge : myGraph.getAllEdges()) {
            if(myGraph.getAvailableEdgesOnlyEdges().contains(edge)) {
                edgeEdgeMap.get(edge.getId()).setAttribute("label", "Checking (weight = " + edge.getWeight() + ")");
                edgeEdgeMap.get(edge.getId()).setAttribute("ui.style", "size: 5px; fill-color: orange;");

            }
            else if(myGraph.getUsedEdges().contains(edge)) {
                edgeEdgeMap.get(edge.getId()).setAttribute("label", "visited (weight = " + edge.getWeight() + ")");
                edgeEdgeMap.get(edge.getId()).setAttribute("ui.style", "size: 5px; fill-color: darkgreen;");
            }
            else {
                edgeEdgeMap.get(edge.getId()).setAttribute("label", "weight = " + edge.getWeight());
                edgeEdgeMap.get(edge.getId()).setAttribute("ui.style", "size: 2px; fill-color: grey;");
            }
        }
    }


    private Graph buildGraphStreamGraph(MyGraph myGraph) {
        System.setProperty("org.graphstream.ui", "javafx");

        Graph graphStreamGraph = new SingleGraph("Built Graph");
        vertexNodeMap = new HashMap<>();
        edgeEdgeMap = new HashMap<>();

        //Add all the vertices from myGraph to GraphStream graph
        for(int i = 0; i < myGraph.getAllVertices().size(); i++) {
            graphStreamGraph.addNode(myGraph.getAllVertices().get(i).getId());
            graphStreamGraph.getNode(i).setAttribute("label", Character.toString((char) 65+i));
            graphStreamGraph.getNode(i).setAttribute("ui.style", "shape:circle;fill-color: yellow;size: 90px; text-alignment: center;");
            vertexNodeMap.put(myGraph.getAllVertices().get(i).getId(), graphStreamGraph.getNode(i));
        }

        //Add all the edges from myGraph to GraphStream graph
        for(int i = 0; i < myGraph.getAllEdges().size(); i++) {
            graphStreamGraph.addEdge(myGraph.getAllEdges().get(i).getId() + "Edge", graphStreamGraph.getNode(myGraph.getAllEdges().get(i).getConnectedVertices()[0].getId()), graphStreamGraph.getNode(myGraph.getAllEdges().get(i).getConnectedVertices()[1].getId()), false);
            graphStreamGraph.getEdge(i).setAttribute("label", "weight = " + (myGraph.getAllEdges().get(i).getWeight()));
            graphStreamGraph.getEdge(i).setAttribute("ui.style", "size: 2px; fill-color: grey;");
            edgeEdgeMap.put(myGraph.getAllEdges().get(i).getId(), graphStreamGraph.getEdge(i));
        }

        return graphStreamGraph;
    }


    private ArrayList<MyGraph> computeAllSteps(MyGraph myGraph, String algorithName) {
        if(Objects.equals(algorithName, "PRIM")) return computePrimSteps(myGraph);
        else if(Objects.equals(algorithName, "KRUSKAL")) return computeKruskalSteps(myGraph);
        else if(Objects.equals(algorithName, "BORUVKA")) return computeBoruvkaSteps(myGraph);
        else return computePrimSteps(myGraph);
    }

    private ArrayList<MyGraph> computePrimSteps(MyGraph myGraph) {
        allSteps = new ArrayList<>();
        MyGraph graph = new MyGraph(myGraph);

        if(graph.getVisitedVertices().size() == 0) {
            graph.startAtVertex(startNodeNum);
        }

        allSteps.add(new MyGraph(graph));

        boolean newStepAvailable = true;
        while(newStepAvailable) {
            //Find available edges; if that's different, then add that to the graph (to visualise the selection process) and visit the next vertex, and add that to the graph.

            ArrayList<Pair<Edge, Vertex>> availableEdges = Prim.findAvailableEdges(graph);
            if(availableEdges.size() > 0) {
                allSteps.add(new MyGraph(graph));
                Prim.expandTree(graph);
                allSteps.add(new MyGraph(graph));
            }
            else {
                newStepAvailable = false;
            }
        }

        //myGraph = primSteps.get(0);
        return allSteps;
    }

    private ArrayList<MyGraph> computeKruskalSteps(MyGraph myGraph) {
        allSteps = new ArrayList<>();
        MyGraph graph = new MyGraph(myGraph);

        allSteps.add(new MyGraph(graph));

        boolean newStepAvailable = true;
        while(newStepAvailable) {
            //Find available edges; if that's different, then add that to the graph (to visualise the selection process) and visit the next vertex, and add that to the graph.
            ArrayList<Pair<Edge, Vertex>> availableEdges = Kruskal.findAvailableEdges(graph);
            if(availableEdges.size() > 0) {
                allSteps.add(new MyGraph(graph));
                Kruskal.expandTree(graph);
                allSteps.add(new MyGraph(graph));
            }
            else {
                newStepAvailable = false;
            }
        }

        //myGraph = primSteps.get(0);
        return allSteps;
    }

    private ArrayList<MyGraph> computeBoruvkaSteps(MyGraph myGraph) {
        allSteps = new ArrayList<>();
        MyGraph graph = new MyGraph(myGraph);

        allSteps.add(new MyGraph(graph));

        //Round 1
        for(Vertex vertex : graph.getAllVertices()) {
            ArrayList<Vertex> segment = new ArrayList<>();
            segment.add(vertex);
            ArrayList<Pair<Edge, Vertex>> availableEdges = Boruvka.findAvailableEdges(graph, segment);
            if (availableEdges.size() > 0) {
                allSteps.add(new MyGraph(graph));
                Boruvka.expandTree(graph);
                allSteps.add(new MyGraph(graph));
            } else {
                return allSteps;
            }
        }

        //Round 2 - do same as above segment wise (which is basically boruvka)
        boolean newStepAvailable = true;
        while(newStepAvailable) {
            //Find available edges; if that's different, then add that to the graph (to visualise the selection process) and visit the next vertex, and add that to the graph.
            for(Vertex vertex : myGraph.getAllVertices()) {
                ArrayList<Pair<Edge, Vertex>> availableEdges = Kruskal.findAvailableEdges(graph);
                if (availableEdges.size() > 0) {
                    allSteps.add(new MyGraph(graph));
                    Kruskal.expandTree(graph);
                    allSteps.add(new MyGraph(graph));
                } else {
                    newStepAvailable = false;
                }
            }
        }

        //myGraph = primSteps.get(0);
        return allSteps;
    }

}
