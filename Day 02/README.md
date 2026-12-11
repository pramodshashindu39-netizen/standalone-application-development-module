# Day 02 - JavaFX TableView, ObservableList & Maven Project Setup

## Overview

On Day 02, I worked on two practical JavaFX projects.

1. **Thogakade Practical** – Learning how to display customer details in a JavaFX `TableView` using `ArrayList` and `ObservableList`.
2. **JavaFX Maven Project Setup** – Learning how to create and run a JavaFX project using Maven with JDK 11.

---

# Part 01 – Thogakade Practical

## Project Folder Structure

```text
Day 02
└── thogakade
    ├── .idea
    ├── out
    ├── src
    │   ├── controller
    │   │   └── CustomerController.java
    │   ├── model
    │   │   └── Customer.java
    │   ├── view
    │   │   └── customer.fxml
    │   └── Main.java
    ├── .gitignore
    └── thogakade.iml
```

## 1. Creating the Customer Model

First, I created a `Customer` class to represent customer information.

Each customer object contains three attributes:

- `name`
- `city`
- `age`

The class includes a constructor, getters, and setters to initialize and access customer details.

```java
public class Customer {
    private String name;
    private String city;
    private int age;

    public Customer(String name, String city, int age) {
        this.name = name;
        this.city = city;
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public String getCity() {
        return city;
    }

    public int getAge() {
        return age;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public void setAge(int age) {
        this.age = age;
    }

    @Override
    public String toString() {
        return "Customer{" +
                "name='" + name + '\'' +
                ", city='" + city + '\'' +
                ", age=" + age +
                '}';
    }
}
```

## 2. Using ArrayList to Store Customer Objects

I used an `ArrayList` to store the customer objects created through the application.

```java
ArrayList<Customer> customerObject = new ArrayList<>();
```

When the user enters customer details and clicks the Add Customer button, a new `Customer` object is created and added to the ArrayList.

```java
String name = txtName.getText();
String city = txtCity.getText();
int age = Integer.parseInt(txtAge.getText());

Customer customer = new Customer(name, city, age);

customerObject.add(customer);
```

**Why ArrayList?**

An `ArrayList` allows us to store multiple customer objects dynamically. However, JavaFX `TableView` does not directly accept an `ArrayList` as its data source.

## 3. Understanding ObservableList

JavaFX `TableView` uses an `ObservableList` to manage its displayed items.

Unlike a normal `ArrayList`, an `ObservableList` can notify registered listeners when elements are added, removed, or replaced. This allows JavaFX controls to respond to changes in the list.

### Converting ArrayList into ObservableList

We can convert the existing ArrayList into an ObservableList using `FXCollections.observableArrayList()`.

```java
ObservableList<Customer> customerObservableList =
        FXCollections.observableArrayList(customerObject);
```

This creates an ObservableList containing the customer objects from the ArrayList.

**Important:** We do not need to add the same customer objects again using a `forEach` loop after this conversion. Doing so would duplicate the entries.

### Using ObservableList Directly

We can also use an ObservableList from the beginning instead of an ArrayList.

```java
ObservableList<Customer> customerList =
        FXCollections.observableArrayList();
```

This allows us to add customer objects directly to the ObservableList.

## 4. Connecting Customer Data with TableView

I used `PropertyValueFactory` to connect the properties of the `Customer` class with the corresponding TableView columns.

```java
tblNameColumn.setCellValueFactory(
        new PropertyValueFactory<>("name")
);

tblAgeColumn.setCellValueFactory(
        new PropertyValueFactory<>("age")
);

tblCityColumn.setCellValueFactory(
        new PropertyValueFactory<>("city")
);
```

The property names passed to `PropertyValueFactory` correspond to the getter methods in the `Customer` class:

| Property name | Getter method |
|---|---|
| `name` | `getName()` |
| `age` | `getAge()` |
| `city` | `getCity()` |

Then, I assigned the ObservableList to the TableView.

```java
tblCustomerView.setItems(customerObservableList);
```

## 5. FXML View

I designed the user interface using Scene Builder.

The interface contains:

- TextFields to enter customer name, age, and city.
- An Add Customer button.
- A TableView with Name, Age, and City columns.
- A Load button to load customer details into the table.

The FXML file is located inside the `view` package, and the controller is connected using `fx:controller`.

## Key Learning Points

- Creating model classes to represent real-world objects.
- Storing objects using `ArrayList`.
- Understanding why JavaFX `TableView` uses `ObservableList`.
- Converting an `ArrayList` into an `ObservableList`.
- Connecting model properties with TableView columns using `PropertyValueFactory`.
- Loading data into a JavaFX TableView.

---

# Part 02 – JavaFX Maven Project Setup

## Project Folder Structure

```text
Day 02
└── demo
    ├── .idea
    ├── .mvn
    ├── src
    │   ├── main
    │   │   ├── java
    │   │   │   ├── controller
    │   │   │   │   └── Sample.java
    │   │   │   ├── Main.java
    │   │   │   └── Starter.java
    │   │   └── resources
    │   │       └── view
    │   │           └── sample.fxml
    │   └── test
    ├── target
    ├── .gitignore
    └── pom.xml
```

## 1. Understanding Maven

Maven is a build automation and project management tool used mainly for Java projects.

It helps developers to:

- Manage project dependencies.
- Compile source code.
- Run tests.
- Package applications.
- Maintain a standard project structure.

## 2. What is Maven Central?

Maven Central is a public repository that stores Java libraries and dependencies.

When a project requires an external library, Maven can download that dependency from Maven Central.

For example, when creating a JavaFX application with JDK 11, we need to add the required JavaFX dependencies to the project.

Maven downloads those dependencies and makes them available to the project.

## 3. Understanding pom.xml

`pom.xml` stands for Project Object Model.

It is the main configuration file of a Maven project.

It contains information such as:

- Project details.
- Dependencies.
- Plugins.
- Build configuration.

Maven reads this file to understand how to build and manage the project.

## 4. Understanding the Maven Project Structure

Maven follows a standard directory structure.

| Directory / File | Purpose |
|---|---|
| `src/main/java` | Contains Java source files. |
| `src/main/resources` | Contains application resources such as FXML and configuration files. |
| `src/test` | Contains test source files. |
| `target` | Stores generated build output. |
| `.mvn` | Contains Maven Wrapper configuration. |
| `pom.xml` | Main Maven project configuration file. |

### Why is FXML inside the resources folder?

FXML files describe the JavaFX user interface. They are application resources rather than Java source files.

Therefore, they are placed inside `src/main/resources`.

During the Maven build process, these resources are copied to the application's classpath so that Java code can load them.

## 5. Understanding the Application Startup

In this project, I used three Java classes:

- `Main.java`
- `Starter.java`
- `Sample.java`

### Main.java

The `Main` class contains the main method. It calls the main method of the `Starter` class.

```java
public class Main {
    public static void main(String[] args) {
        Starter.main();
    }
}
```

### Starter.java

The `Starter` class extends the JavaFX `Application` class.

```java
public class Starter extends Application {

    public static void main() {
        launch();
    }

    @Override
    public void start(Stage stage) throws Exception {

        stage.setScene(
            new Scene(
                FXMLLoader.load(
                    getClass().getResource("/view/sample.fxml")
                )
            )
        );

        stage.show();
    }
}
```

### Sample.java

The `Sample` class is the controller class connected to the FXML file.

```java
package controller;

public class Sample {
}
```

### Application Startup Flow

The application follows this sequence:

1. The application starts from `Main.java`.
2. `Main.java` calls `Starter.main()`.
3. `Starter.main()` calls `launch()`.
4. JavaFX initializes the application lifecycle.
5. JavaFX calls the overridden `start(Stage stage)` method.
6. `FXMLLoader` loads `sample.fxml`.
7. A `Scene` is created using the loaded FXML layout.
8. The Scene is assigned to the Stage.
9. `stage.show()` displays the application window.

**Important:** Since `sample.fxml` is located inside `src/main/resources/view`, using `/view/sample.fxml` accesses it from the classpath root.

## 6. Understanding JavaFX Application Components

| Component | Description |
|---|---|
| `Application` | Base class for JavaFX applications. |
| `Stage` | Represents the main application window. |
| `Scene` | Holds the content displayed inside a Stage. |
| `FXMLLoader` | Loads the user interface defined in an FXML file. |
| `Controller` | Handles user interactions and connects the UI with application logic. |

## 7. Why Do We Need Maven for JavaFX with JDK 11?

From JDK 11 onwards, JavaFX is no longer bundled with the JDK.

Therefore, JavaFX libraries need to be added separately to the project.

Maven makes this easier by managing the required JavaFX dependencies through the `pom.xml` file.

## Key Learning Points

- Understanding Maven and its purpose.
- Understanding Maven Central and dependency management.
- Learning the purpose of `pom.xml`.
- Understanding the standard Maven directory structure.
- Separating Java source files from application resources.
- Understanding the JavaFX application startup lifecycle.
- Loading FXML files using `FXMLLoader`.
- Setting up a JavaFX project with JDK 11 and Maven.

---

# Day 02 – Summary

On Day 02, I worked with two JavaFX projects and explored different aspects of JavaFX development.

The first practical helped me understand how to store customer objects using `ArrayList`, convert them into an `ObservableList`, and display them using a JavaFX `TableView`.

The second practical introduced me to Maven project management, dependency handling, and setting up JavaFX with JDK 11.

Both practicals helped me improve my understanding of JavaFX application development and project structure.