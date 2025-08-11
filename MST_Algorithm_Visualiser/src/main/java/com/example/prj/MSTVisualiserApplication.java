package com.example.prj;

import javafx.animation.FadeTransition;
import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.EventHandler;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.TextAlignment;
import javafx.stage.Stage;
import javafx.util.Duration;

import java.util.Arrays;
import java.util.List;

public class MSTVisualiserApplication extends Application {

    public enum ViewType {//Ensure to put in order
        SINGLE,
        DOUBLE,
        TRIPLE
    }

    public enum Algorithm {
        PRIM,
        KRUSKAL,
        BORUVKA
////        PRIM_NODE_DEPTH,
////        PRIM_NODE_DEGREE
    }

    private int numNodes = 5;
    private int startNodeNum = 0;

    private String firstGraphAlgo = "PRIM";
    private String secondGraphAlgo = "KRUSKAL";
    private String thirdGraphAlgo = "BORUVKA";

    public static void main(String[] args) {launch();}

    @Override
    public void start(Stage initialStage) {
        initialStage.setTitle("Minimum Spanning Tree Visualisation Application!");

        EventHandler<MouseEvent> eventHandlerToMenu = e -> menuPage(initialStage);
        EventHandler<MouseEvent> eventHandlerToInfo = e -> infoPage(initialStage);

        initialStage.setScene(welcomeScreen(eventHandlerToMenu, eventHandlerToInfo));
        initialStage.show();
    }

    private Scene welcomeScreen(EventHandler<MouseEvent> eventHandlerToMenu, EventHandler<MouseEvent> eventHandlerToInfo) {
        Region topSpace = new Region();
        VBox.setVgrow(topSpace, Priority.ALWAYS);

        Label welcomeLabel = new Label("Welcome to Minimum Spanning Tree Visualisation");
        welcomeLabel.setAlignment(Pos.CENTER);
        welcomeLabel.setPrefSize(720, 180);
        welcomeLabel.setFont(new javafx.scene.text.Font("System", 30));

        Button startingButton = new Button("Click to Begin");
        startingButton.setPrefSize(360, 90);
        startingButton.setAlignment(Pos.CENTER);
        startingButton.setOnMouseClicked(eventHandlerToMenu);

        Region endSpace = new Region();
        VBox.setVgrow(endSpace, Priority.ALWAYS);

        Button infoButton = new Button("Click to view info before starting");
        infoButton.setPrefSize(270, 67.5);
        infoButton.setAlignment(Pos.CENTER);
        infoButton.setOnMouseClicked(eventHandlerToInfo);


        VBox box = new VBox(topSpace, welcomeLabel, startingButton, infoButton, endSpace);
        box.setMaxSize(1500, 750);
        box.setAlignment(Pos.CENTER);
        box.getStyleClass().add("color-palette");
        box.setBackground(new Background(new BackgroundFill(javafx.scene.paint.Color.MISTYROSE, CornerRadii.EMPTY, Insets.EMPTY)));
        box.setBorder(new Border(new BorderStroke(javafx.scene.paint.Color.ORANGERED, BorderStrokeStyle.SOLID, CornerRadii.EMPTY, BorderWidths.DEFAULT)));

        FadeTransition fadeIn = new FadeTransition(Duration.seconds(4), welcomeLabel);
        fadeIn.setFromValue(0);
        fadeIn.setToValue(1);
        fadeIn.setCycleCount(1);

        fadeIn.play();


        return new Scene(box, 1200,700, javafx.scene.paint.Color.MISTYROSE);
    }


    public void menuPage(Stage menuStage) {
        menuStage.setTitle("Menu Screen - MST Visualiser");


        menuStage.setScene((menuScreen(menuStage)));
        menuStage.show();
    }

    private Scene menuScreen(Stage menuStage) {

        VBox box = new VBox();
        box.setMaxSize(1500, 750);
        box.setSpacing(25);
        box.setAlignment(Pos.CENTER);
        box.getStyleClass().add("color-palette");
        box.setBackground(new Background(new BackgroundFill(Color.MISTYROSE, CornerRadii.EMPTY, Insets.EMPTY)));
        box.setBorder(new Border(new BorderStroke(Color.ORANGERED, BorderStrokeStyle.SOLID, CornerRadii.EMPTY, BorderWidths.DEFAULT)));

        Region topSpace = new Region();
        VBox.setVgrow(topSpace, Priority.ALWAYS);
        box.getChildren().add(topSpace);

        Label infoLabel = new Label("Please Select Your View Type");
        infoLabel.setAlignment(Pos.CENTER);
        //infoLabel.setPrefSize(720, 180);
        infoLabel.setFont(new javafx.scene.text.Font("System", 25));

        box.getChildren().addAll(infoLabel);


        for(ViewType viewType : ViewType.values()) {
            String name = getNameFromViewTypeEnum(viewType);
            Button algButton = new Button(name);
            algButton.setPrefSize(270, 67.5);
            algButton.setAlignment(Pos.CENTER);
            //algButton.setStyle("-fx-font-size:20");
            EventHandler<MouseEvent> eventHandler = e -> GraphPage(menuStage, viewType);
            algButton.setOnMouseClicked(eventHandler);
            box.getChildren().add(algButton);
        }

        Region middleSpace = new Region();
        VBox.setVgrow(middleSpace, Priority.ALWAYS);
        box.getChildren().add(middleSpace);

        Label graphInfoLabel = new Label("Configure Your Graph (optional)");
        infoLabel.setAlignment(Pos.CENTER);
        //infoLabel.setPrefSize(720, 180);
        infoLabel.setFont(new javafx.scene.text.Font("System", 20));

        Button graphConfigButton = new Button("Graph Config");
        graphConfigButton.setPrefSize(270, 67.5);
        graphConfigButton.setAlignment(Pos.CENTER);
        graphConfigButton.setOnMouseClicked(e -> graphConfigPage(menuStage));

        Button infoPageButton = new Button("Info Page");
        infoPageButton.setPrefSize(270, 67.5);
        infoPageButton.setAlignment(Pos.CENTER);
        infoPageButton.setOnMouseClicked(e -> infoPage(menuStage));

        box.getChildren().addAll(graphInfoLabel, graphConfigButton, infoPageButton);

        Region endSpace = new Region();
        VBox.setVgrow(endSpace, Priority.ALWAYS);
        box.getChildren().add(endSpace);

        return new Scene(box, 1200,700, Color.MISTYROSE);
    }



    public void infoPage(Stage infoStage) {
        infoStage.setTitle("Information Screen - MST Visualiser");

        EventHandler<MouseEvent> eventHandlerToMenu = e -> menuPage(infoStage);

        infoStage.setScene(infoScreen(eventHandlerToMenu));
        infoStage.show();
    }

    private Scene infoScreen(EventHandler<MouseEvent> eventHandlerToMenu) {
        Region topSpace = new Region();
        topSpace.setMinHeight(50);
        //VBox.setVgrow(topSpace, Priority.ALWAYS);

        Label welcomeLabel = new Label("Welcome to MST Visualiser");
        welcomeLabel.setAlignment(Pos.CENTER);
        welcomeLabel.setPrefSize(720, 50);
        welcomeLabel.setUnderline(true);
        welcomeLabel.setFont(new javafx.scene.text.Font("System", 30));

        Label secondWelcomeLabel = new Label("Here is some information before you get started");
        secondWelcomeLabel.setAlignment(Pos.CENTER);
        secondWelcomeLabel.setPrefSize(720, 50);
        secondWelcomeLabel.setFont(new javafx.scene.text.Font("System", 25));

        Label infoLabel = new Label(getInfoPageText());
        infoLabel.setAlignment(Pos.CENTER_LEFT);
        infoLabel.setWrapText(true);
        infoLabel.setPrefSize(720, 400);
        infoLabel.setFont(new javafx.scene.text.Font("System", 20));

        Button menuButton = new Button("Click to go to Menu");
        menuButton.setPrefSize(360, 90);
        menuButton.setAlignment(Pos.CENTER);
        menuButton.setOnMouseClicked(eventHandlerToMenu);

        VBox box = new VBox(topSpace, welcomeLabel, secondWelcomeLabel, infoLabel, menuButton);
        box.setMaxSize(1500, 750);
        box.setAlignment(Pos.TOP_CENTER);
        box.getStyleClass().add("color-palette");
        box.setBackground(new Background(new BackgroundFill(Color.LIGHTBLUE, CornerRadii.EMPTY, Insets.EMPTY)));
        box.setBorder(new Border(new BorderStroke(javafx.scene.paint.Color.ORANGERED, BorderStrokeStyle.SOLID, CornerRadii.EMPTY, BorderWidths.DEFAULT)));


        return new Scene(box, 1200,700, javafx.scene.paint.Color.MISTYROSE);
    }




    private void GraphPage(Stage graphStage, ViewType viewType) {
        graphStage.setTitle(getNameFromViewTypeEnum(viewType) + " - MST Visualiser");

        EventHandler<MouseEvent> backHandler = e -> menuPage(graphStage);

        graphStage.setScene(graphScene(viewType, backHandler));
        graphStage.show();
    }

    private Scene graphScene(ViewType viewType, EventHandler<MouseEvent> backHandler) {
        MyGraph myGraph = MyGraphGenerator.generateGraph(numNodes);
        int numBoxes = getNumberFromViewTypeEnum(viewType);


        HBox box = new HBox();
        box.setMaxSize(1500, 750);
        box.setPrefSize(775, 380);
        box.setSpacing(25);
        box.setAlignment(Pos.CENTER);
        box.getStyleClass().add("color-palette");
        box.setBackground(new Background(new BackgroundFill(javafx.scene.paint.Color.MISTYROSE, CornerRadii.EMPTY, Insets.EMPTY)));
        box.setBorder(new Border(new BorderStroke(Color.LAVENDER, BorderStrokeStyle.SOLID, CornerRadii.EMPTY, BorderWidths.DEFAULT)));

        for(int i = 0; i < numBoxes; i++) {
            String algoName = algoNameFromList(i);
            box.getChildren().add(graphVBox(myGraph, algoName, i + 1));
        }

        VBox vBox = new VBox();
        vBox.setMaxSize(1500, 750);
        //vBox.setSpacing(25);
        vBox.setAlignment(Pos.CENTER);
        vBox.getStyleClass().add("color-palette");
        vBox.setBackground(new Background(new BackgroundFill(Color.ROSYBROWN, CornerRadii.EMPTY, Insets.EMPTY)));
        vBox.setBorder(new Border(new BorderStroke(javafx.scene.paint.Color.ORANGERED, BorderStrokeStyle.SOLID, CornerRadii.EMPTY, BorderWidths.DEFAULT)));

        Button backButton = new Button("Back to Menu Page");
        backButton.setOnMouseClicked(backHandler);

        vBox.getChildren().addAll(box, backButton);

        return new Scene(vBox, 800,400, javafx.scene.paint.Color.MISTYROSE);
    }

    private VBox graphVBox(MyGraph myGraph, String algoName, int displayNumber) {

        //Separate GraphDisplays for all, but remember to duplicate MyGraph - this would need to start at top and be fed in
        GraphDisplay display1 = new GraphDisplay(myGraph, algoName, displayNumber, startNodeNum);
        display1.displayGraph();
        //GraphDisplay.displayGraph(4);

        Label algoHeader = new Label("GRAPH: " + displayNumber + "    |    ALGORITHM: " + algoName);

        Label algoInfo = new Label(algoLabelText(algoName));
        algoInfo.setTextAlignment(TextAlignment.CENTER);
        algoInfo.setWrapText(true);
        algoInfo.setMaxWidth(150);

        Button firstStepButton = new Button("<<-- First Step");
        firstStepButton.setOnMouseClicked(mouseEvent -> display1.graphFirstStep());

        Button stepBackButton = new Button("<-- Step Back");
        stepBackButton.setOnMouseClicked(mouseEvent -> display1.graphPrevStep());

        Button stepButton = new Button("--> Step Forward");
        stepButton.setOnMouseClicked(mouseEvent -> display1.graphNextStep());

        Button endButton = new Button("-->> Last Step");
        endButton.setOnMouseClicked(mouseEvent -> display1.graphEndStep());

        GridPane buttonPane = new GridPane();
        buttonPane.setAlignment(Pos.CENTER);
        buttonPane.addRow(0, firstStepButton, stepBackButton, stepButton, endButton);


        VBox box = new VBox();
        box.setMaxSize(1500, 750);
        box.setSpacing(25);
        box.setAlignment(Pos.CENTER);
        box.getStyleClass().add("color-palette");
        box.setBackground(new Background(new BackgroundFill(javafx.scene.paint.Color.MISTYROSE, CornerRadii.EMPTY, Insets.EMPTY)));
        box.setBorder(new Border(new BorderStroke(javafx.scene.paint.Color.ORANGERED, BorderStrokeStyle.SOLID, CornerRadii.EMPTY, BorderWidths.DEFAULT)));

        box.getChildren().addAll(algoHeader, algoInfo, buttonPane);

        return box;
    }

    public void graphConfigPage(Stage graphConfigStage) {
        graphConfigStage.setTitle("Graph Config - MST Visualiser");

        EventHandler<MouseEvent> backHandler = e -> menuPage(graphConfigStage);

        graphConfigStage.setScene((graphConfigScreen(backHandler)));
        graphConfigStage.show();
    }

    private Scene graphConfigScreen(EventHandler<MouseEvent> backHandler) {
        VBox box = new VBox();
        box.setMaxSize(1500, 750);
        box.setSpacing(25);
        box.setAlignment(Pos.CENTER);
        box.getStyleClass().add("color-palette");
        box.setBackground(new Background(new BackgroundFill(Color.BEIGE, CornerRadii.EMPTY, Insets.EMPTY)));
        box.setBorder(new Border(new BorderStroke(javafx.scene.paint.Color.ORANGERED, BorderStrokeStyle.SOLID, CornerRadii.EMPTY, BorderWidths.DEFAULT)));

        Region topSpace = new Region();
        VBox.setVgrow(topSpace, Priority.ALWAYS);

        Label infoLabel = new Label("Enter How Many Nodes You Would Like in Your Graph (Max 50)");
        infoLabel.setAlignment(Pos.CENTER);
        //infoLabel.setPrefSize(720, 180);
        infoLabel.setFont(new javafx.scene.text.Font("System", 15));
        Label infoLabel2 = new Label("And The Node You Would Like to Start with (applies for Prim only)");
        infoLabel2.setAlignment(Pos.CENTER);
        //infoLabel2.setPrefSize(720, 180);
        infoLabel2.setFont(new javafx.scene.text.Font("System", 15));

        Label graphNodes = new Label("Number of Nodes in Graph ");
        TextField nodesTextField = new TextField();
        Label startingNode = new Label("Starting Node (Prim only) ");
        TextField startNodeTextField = new TextField();
        Button submit = new Button("Submit");
        submit.setOnMouseClicked(e -> {
            int nodesNumber = 0;
            try{
                if (!nodesTextField.getText().equals(""))
                    nodesNumber = Integer.parseInt(nodesTextField.getText());
            } catch (NumberFormatException ex) {
                ex.printStackTrace();
            }
            if(nodesNumber >= 1 && nodesNumber <= 50) {
                numNodes = nodesNumber;
            }
            int startingNodeNum = 0;
            try{
                if (!startNodeTextField.getText().equals(""))
                    startingNodeNum = Integer.parseInt(startNodeTextField.getText());
            } catch (NumberFormatException ex) {
                ex.printStackTrace();
            }
            if(startingNodeNum >= 0 && startingNodeNum < numNodes) {
                startNodeNum = startingNodeNum;
            }
        }
        );

        GridPane textPane = new GridPane();
        textPane.setAlignment(Pos.CENTER);
        textPane.addRow(0, graphNodes, nodesTextField);
        textPane.addRow(1, startingNode, startNodeTextField);
        textPane.addRow(2, submit);


        Region firstMiddleSpace = new Region();
        VBox.setVgrow(firstMiddleSpace, Priority.ALWAYS);


        GridPane algoSelectionPane = new GridPane();
        algoSelectionPane.setAlignment(Pos.CENTER);

        ComboBox<String> comboBox1 = new ComboBox<String>(getAlgorithmEnumStringsAsList());
        comboBox1.setPromptText(firstGraphAlgo);
        comboBox1.setEditable(true);
        comboBox1.valueProperty().addListener((ov, t, t1) -> {
            if(getAlgorithmEnumStringsAsList().contains(t1.toUpperCase())) firstGraphAlgo = t1.toUpperCase();
        });

        ComboBox<String> comboBox2 = new ComboBox<String>(getAlgorithmEnumStringsAsList());
        comboBox2.setPromptText(secondGraphAlgo);
        comboBox2.setEditable(true);
        comboBox2.valueProperty().addListener((ov, t, t1) -> {
            if(getAlgorithmEnumStringsAsList().contains(t1.toUpperCase())) secondGraphAlgo = t1.toUpperCase();
        });

        ComboBox<String> comboBox3 = new ComboBox<String>(getAlgorithmEnumStringsAsList());
        comboBox3.setPromptText(thirdGraphAlgo);
        comboBox3.setEditable(true);
        comboBox1.valueProperty().addListener((ov, t, t1) -> {
            if(getAlgorithmEnumStringsAsList().contains(t1.toUpperCase())) thirdGraphAlgo = t1.toUpperCase();
        });

        Label firstComboLabel = new Label("Algorithm on First Graph:");
        Label secondComboLabel = new Label("Algorithm on Second Graph:");
        Label thirdComboLabel = new Label("Algorithm on Third Graph:");


        algoSelectionPane.addRow(0, firstComboLabel, secondComboLabel, thirdComboLabel);
        algoSelectionPane.addRow(1, comboBox1, comboBox2, comboBox3);



        Region secondMiddleSpace = new Region();
        VBox.setVgrow(secondMiddleSpace, Priority.ALWAYS);

        Button backButton = new Button("Back to Menu Page");
        backButton.setPrefSize(270, 67.5);
        backButton.setAlignment(Pos.CENTER);
        backButton.setOnMouseClicked(backHandler);

        Region endSpace = new Region();
        VBox.setVgrow(endSpace, Priority.ALWAYS);

        box.getChildren().addAll(topSpace, infoLabel, infoLabel2, textPane, firstMiddleSpace, algoSelectionPane, secondMiddleSpace, backButton, endSpace);

        return new Scene(box, 1200,700, Color.BEIGE);
    }

    private String getNameFromViewTypeEnum(ViewType viewType) {
        String name = viewType.name().toLowerCase();
        name = name.substring(0, 1).toUpperCase() + name.substring(1) + " Algorithm View";
        return name;
    }

    private int getNumberFromViewTypeEnum(ViewType viewType) {
        for(int i = 0; i < ViewType.values().length; i++) {
            if(ViewType.values()[i] == viewType) return i + 1;
        }
        return 0;
    }

    private ObservableList<String> getAlgorithmEnumStringsAsList() {
        ObservableList<String> algorithmStringList = FXCollections.observableArrayList();
        for(Algorithm algorithm : Algorithm.values()) {
            algorithmStringList.add(algorithm.name());
        }
        return algorithmStringList;
    }

    private String algoLabelText(String algoName) {
        return switch (algoName) {
            case "PRIM" -> "Prim's Algorithm chooses the next node by selecting the least weighted edge outgoing from all current nodes in the tree, which would not cause a cycle to form \n\n";
            case "KRUSKAL" -> "Kruskal's Algorithm selects and adds the least weighted edge to the tree which does not form a cycle, until all nodes are added to the tree\n\n\n\n";
            case "BORUVKA" -> "Boruvka's Algorithm first loops through each node (in alphabetical order), and selects the least weighted edge outgoing from it; it then connects the segments by the least weighted edge";
            default -> "Some Error";
        };
    }

    private String getInfoPageText() {
        return "1) This program will display an undirected graph, on which 3 algorithms will be run to find a Minimum Spanning Tree. These 3 are: Prim's, Boruvka's, and Kruskal's Algorithms\n\n" +
                "2) This application is intended for those who already have some basic knowledge about (any) these algorithms, and are looking to deepen their understanding\n\n" +
                "3) It is recommended to first go to the Graph Config page, visitable from the menu page, to set your graph preferences\n\n" +
                "4) Once a graph is open, do not attempt to 'x' the graph window (as this will close the whole program); instead minimise it.";
    }

    private String algoNameFromList(int i) {
        List<String> selectedAlgoNames = Arrays.asList(firstGraphAlgo, secondGraphAlgo, thirdGraphAlgo);
        return selectedAlgoNames.get(i);
    }

}