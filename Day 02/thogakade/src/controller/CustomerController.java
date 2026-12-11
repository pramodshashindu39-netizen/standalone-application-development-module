package controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import model.Customer;

import java.util.ArrayList;
import java.util.Observable;
import java.util.Properties;

public class CustomerController {
    public TextField txtName;
    public TextField txtAge;
    public TextField txtCity;
    public TableView tblCustomerView;
    public TableColumn tblNameColumn;
    public TableColumn tblAgeColumn;
    public TableColumn tblCityColumn;

    ArrayList<Customer> customerObject = new ArrayList<>();


    public void btnAddCustomerAction(ActionEvent actionEvent) {
        String name = txtName.getText();
        String city = txtCity.getText();
        int age = Integer.parseInt(txtAge.getText());

        txtName.setText(" ");
        txtCity.setText(" ");
        txtAge.setText(" ");

        customerObject.add(new Customer(name, city, age));

        System.out.println(customerObject);
    }

    public void btnLoadCustomersAction(ActionEvent actionEvent) {
        loadTable();
    }

    public void loadTable(){
        tblNameColumn.setCellValueFactory(new PropertyValueFactory<>("name"));
        tblAgeColumn.setCellValueFactory(new PropertyValueFactory<>("age"));
        tblCityColumn.setCellValueFactory(new PropertyValueFactory<>("city"));

        ObservableList<Customer> customerObservableList= FXCollections.observableArrayList(customerObject);

        customerObject.forEach( customer -> {
            customerObservableList.add(customer);
        });

        tblCustomerView.setItems(customerObservableList);


    }
}
