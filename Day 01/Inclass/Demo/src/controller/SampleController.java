package controller;

import javafx.event.ActionEvent;
import javafx.scene.control.TextField;
import model.Customer;

public class SampleController{

    public TextField id;
    public TextField salary;
    public TextField name;
    public TextField email;
    public TextField address;
    public TextField postalcode;



    public void buttonClicked(ActionEvent actionEvent) {
        String custid= id.getText();
        String custsalary=salary.getText();
        String custname=name.getText();
        String custemail = email.getText();
        String custaddress=address.getText();
        String custpostalcode=postalcode.getText();

        Customer c=new Customer(custid,custname,custaddress,custemail,custpostalcode);
        System.out.println(c);
    }
}
