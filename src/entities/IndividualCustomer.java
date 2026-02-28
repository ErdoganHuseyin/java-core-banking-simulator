package entities;

public class IndividualCustomer extends Customer{
    private String name;
    private String surname;
    private String tcNo;


    public IndividualCustomer(){

    }

    public IndividualCustomer(String name, String surname, String tcNo,int id,String musteriNo){
        super(id,musteriNo);
        this.name=name;
        this.surname=surname;
        this.tcNo=tcNo;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSurname() {
        return surname;
    }

    public void setSurname(String surname) {
        this.surname = surname;
    }

    public String getTcNo() {
        return tcNo;
    }

    public void setTcNo(String tcNo) {
        this.tcNo = tcNo;
    }
}
