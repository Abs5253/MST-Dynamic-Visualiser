# MST Educational Application - Dynamic Algorithm Visualiser
An interactive educational application for exploring and comparing Minimum Spanning Tree (MST) algorithms - **Prim's**, **Kruskal's**, and **Borůvka's** - developed using JavaFX with a clean MVC architecture and modular design. This project combines thorough Graph Theory pedagogy research with an engaging, modern system to help learners understand MST concepts intuitively, allowing them to visualise multiple algorithms side-bye-side and progressing through to understand the nuances of each algorithm as the MST is constructed.


---


## 🎯 Features

This simple desktop application provides a hands-on learning environment for MST algorithms, allowing users to interactively manipulate graph nodes, step through each algorithm at their own pace, comparing up to three MST algorithms side-bye-side with customisable graphs. This project was informed by thorough pedagogical research into Graph theory and existing MST teaching tools, incorporating key educational design principles to enhance learning experience.

- **Custom Graph Generation** – customise number of nodes & starting node for custom weighted/undirected graphs
- **Algorithm Visualisation (Prim’s, Kruskal’s, Borůvka’s)** – see selected algorithms side-by-side in movable windows
- **Multiple Graph Views**: View 1–3 algorithms simultaneously, to easily understand nuances of each algorithm
- **Step-by-Step Execution** – navigate through the algorithm at own pace with simple controls
- **Interactive Display** – Highlights edges and vertices with intuitive colours to display algorithm progress
- **Node Interaction**: Drag and reposition nodes fluidly for easy and customisable engaging viewing
- **MVC Architecture** – Separation of Model, View, and Controller for clean & maintainable code


<p align="center">
  <img src="MST_Algorithm_Visualiser/assets/Algorithm_Viewer_Example.png" alt="Algorithm_Viewer_Example" width="700"/>
</p>

---


## 🛠 Technology Stack

- **Java** for all logic
- **JavaFX** for modern UI
- **GraphStream** (Java Library) for graph display

- **Maven** for build management
- **Git & GitHub** for version control
- **OOP Principles** with MVC design


---


## 👨‍💻 Technical Highlights
- **End-to-End Development** – Designed, implemented, and tested the entire application lifecycle independently, from initial concept to final deployment.  
- **Algorithm Implementation** – Coded Borůvka’s, Kruskal’s, and Prim’s Minimum Spanning Tree algorithms from scratch, ensuring correctness and optimising for clarity and performance.  
- **Custom Graph Data Structures** – Built and integrated core graph representations (`MyGraph`, `Vertex`, `Edge`) tailored for algorithmic efficiency and visualisation needs.  
- **Interactive Visualisation** – Developed a dynamic JavaFX-based view (`GraphDisplay`) for real-time rendering of algorithm execution.  
- **MVC Architecture Design** – Structured the project into clear Model, View, and Controller layers to maximise modularity, ease of maintenance, and scalability.  
- **Iterative Development Process** – Followed a build-test-refine cycle for each component, using small, testable increments to quickly identify and fix issues.  
- **Code Quality & Documentation** – Maintained clean, readable code with inline comments and a detailed report (availabe at request) to facilitate understanding and potential future expansion.  


---


## 🔒 Public Repository Disclaimer
This system was developed as an individual project, with Abs (me) being the sole author. Details may have been limited for privacy. This public repository is intended to demonstrate & showcase the final design, architecture, and implementation etc, and is not intended for commercial use.

✨ Sole Author: Abs (me)


---


## 🏗️ Architecture & Design


The application follows a Model–View–Controller (MVC) design patter, separating responsibilities into 3 parts:
- **Model**: Graph representation & algorithm logic
- **View**: JavaFX UI components
- **Controller**: Event handling & coordination

<p align="center">
  <img src="MST_Algorithm_Visualiser/assets/Architecture_Diagram.drawio.png" alt="Architecture_Diagram.drawio" width="700"/>
</p>



## 🚀 Build & Run
Simply download & run the terminal command (inside project directory):  
```bash
mvn clean javafx:run
```
Prerequisites: Java, Maven
