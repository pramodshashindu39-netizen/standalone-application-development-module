package model;

public class Customer {
    private String id;
    private String name;
    private String address;
    private String email;
    //private int phonenb;
    private String postalcode;

    public Customer(String id,String name,String address,String email,String postalcode){
        this.id=id;
        this.name=name;
        this.email=email;
        this.address=address;
       // this.phonenb=phonenb;
        this.postalcode=postalcode;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    //public int getPhonenb() {
    //    return phonenb;
    //}

    //public void setPhonenb(String phonenb) {
      //  this.phonenb = phonenb;
    //}

    public String getPostalcode() {
        return postalcode;
    }

    public void setPostalcode(String postalcode) {
        this.postalcode = postalcode;
    }


    @Override
    public String toString() {
        return "SampleController{" +
                "id=" + id +
               // ", salary=" + salary +
                ", name=" + name +
                ", email=" + email +
                ", address=" + address +
                ", postalcode=" + postalcode +
                '}';
    }
}
