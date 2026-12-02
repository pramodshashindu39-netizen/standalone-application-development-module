# Day 01 - Introduction to Standalone Application Development & JavaFX

This document covers the key concepts learned on Day 01, including software classification, standalone vs. web applications, MVC architecture, and the fundamentals of setting up a JavaFX project using IntelliJ IDEA and Scene Builder.

---

## 1. Software Classification

Software can be broadly classified into two main categories:

### A. System Software

System software is designed to manage computer hardware and provide a platform for running application software.

**Examples:**
1. **Operating Systems** - Windows, Linux, macOS
2. **Device Drivers** - Graphics drivers, printer drivers
3. **Firmware** - BIOS and other embedded firmware
4. **Utility Software** - Antivirus software, disk cleanup tools
5. **Language Translators** - Compilers, interpreters, and assemblers

### B. Application Software

Application software is designed to help end-users perform specific tasks.

**Main Categories:**

1. **Desktop Applications:** Applications that run on desktop operating systems.
   - Technologies: Java Swing, JavaFX, Electron

2. **Web Applications:** Applications accessed through web browsers.
   - Technologies: HTML, CSS, JavaScript, React, Bootstrap

3. **Mobile Applications:** Applications developed for mobile devices.
   - Technologies: Kotlin, Flutter, Dart

4. **Embedded Applications:** Software developed to operate within embedded systems.
   - Technologies: C, C++

5. **Hybrid & Cross-Platform Applications:** Applications designed to run across multiple platforms using a shared codebase.
   - Technologies: Flutter, React Native, Electron

---

## 2. Standalone Applications vs. Web Applications

### A. Standalone Applications

A standalone application runs independently on a user's device without requiring a web browser.

- The user interface and application logic typically execute locally.
- It can operate without an internet connection, depending on its functionality.
- It may use a local database or communicate with remote servers and databases.

**Examples:** Desktop applications developed using JavaFX and Java Swing.

### B. Web Applications

A web application follows a Client-Server architecture. Users access the application through a web browser.

**Basic Working Flow:**

1. The user interacts with the application through a web browser (Client).
2. The browser sends an HTTP request to a Web Server.
3. The server processes the request and executes the required application logic.
4. The server may communicate with a database to retrieve or store information.
5. The server sends a response back to the client.
6. The browser displays the response to the user.

**Basic Architecture:**

```text
User
  |
  v
Web Browser (Client)
  |
  | HTTP Request
  v
Web Server
  |
  v
Application Logic
  |
  v
Database
  |
  v
HTTP Response
  |
  v
Web Browser (Client)
```

---

## 3. Setting Up IntelliJ IDEA with Scene Builder & MVC Architecture

### A. Project Creation

The JavaFX project was created using IntelliJ IDEA with the following configurations:

1. Open IntelliJ IDEA and create a new project.
2. Provide a suitable project name.
3. Select **IntelliJ** as the Build System.
4. Select **JDK 1.8** as the Project SDK.

### B. MVC Architecture Setup

MVC (Model-View-Controller) is a software architectural pattern that separates an application into three main components.

**Main Components:**

- **Model:** Manages application data and business logic.
- **View:** Represents the user interface. In this project, FXML files are used to define the UI.
- **Controller:** Handles user interactions and connects the View with the Model.

**Project Package Structure:**

```text
src
 ├── model
 ├── view
 │    └── sample.fxml
 └── controller
      └── Controller.java
```

**Setup Steps:**

1. Inside the `src` folder, create three packages:
   - `model`
   - `view`
   - `controller`
2. Create an `.fxml` file inside the `view` package.
3. Open the FXML file using Scene Builder.
4. Navigate to the **Controller** tab in Scene Builder.
5. Set the fully qualified controller class name in the **Controller Class** field.

### C. Connecting Java with JavaFX (`Main.java`)

The `Main.java` class is responsible for launching the JavaFX application.

**Important Steps:**

1. Extend the `Application` class from `javafx.application.Application`.
2. Override the `start(Stage primaryStage)` method.
3. Load the FXML file using `FXMLLoader`.
4. Create a `Scene` using the loaded FXML content.
5. Set the Scene on the primary Stage.
6. Display the application window using `primaryStage.show()`.
7. Call `launch(args)` inside the `main()` method to start the JavaFX application lifecycle.

**Example:**

```java
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Main extends Application {

    @Override
    public void start(Stage primaryStage) throws Exception {
        primaryStage.setScene(
            new Scene(FXMLLoader.load(
                getClass().getResource("view/sample.fxml")
            ))
        );

        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
```

---

## 4. Core Components of a JavaFX UI

A JavaFX application interface is organized into a hierarchy of components.

### A. Stage

- The main window of a JavaFX application.
- Represents the top-level container.
- Similar to a `JFrame` in Java Swing.

### B. Scene

- Holds the content displayed inside a Stage.
- Contains the root node of the user interface.

### C. Root Layout

- The root container inside a Scene.
- Used to organize and arrange UI components.
- Examples: `AnchorPane`, `VBox`, `HBox`, `BorderPane`.

### D. Nodes

- Individual elements that make up the user interface.
- Examples: `Button`, `Label`, `TextField`, `ImageView`.

**JavaFX UI Hierarchy:**

```text
Stage
 └── Scene
      └── Root Layout
           ├── Button
           ├── Label
           ├── TextField
           └── ImageView
```

---

## 5. Key Takeaways

- Software is broadly classified into System Software and Application Software.
- Standalone applications and web applications differ in how they are deployed and accessed.
- MVC architecture separates application responsibilities into Model, View, and Controller.
- Scene Builder provides a visual way to design JavaFX user interfaces using FXML.
- JavaFX applications use the Stage, Scene, Root Layout, and Nodes hierarchy.
- The `Application` class provides the basic lifecycle for JavaFX applications.

---

**Technologies & Tools Used:**

- Java
- JavaFX
- IntelliJ IDEA
- Scene Builder
- JDK 1.8

**End of Day 01 Notes**