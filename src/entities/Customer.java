package entities;

public abstract class Customer {
    private int id;
    private String customerNo;

    public Customer(){

    }
    public  Customer(int id,String musteriNo){
        this.id=id;
        this.customerNo =musteriNo;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getCustomerNo() {
        return customerNo;
    }

    public void setCustomerNo(String customerNo) {
        this.customerNo = customerNo;
    }
}
