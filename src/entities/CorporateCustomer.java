package entities;

public class CorporateCustomer extends Customer{
    private String companyName;
    private String taxNo;

    public CorporateCustomer(){

    }

    public CorporateCustomer(String companyName,String taxNo,int id,String musteriNo){
        super(id,musteriNo);
        this.companyName=companyName;
        this.taxNo=taxNo;
    }

    public String getCompanyName() {
        return companyName;
    }

    public void setCompanyName(String companyName) {
        this.companyName = companyName;
    }

    public String getTaxNo() {
        return taxNo;
    }

    public void setTaxNo(String taxNo) {
        this.taxNo = taxNo;
    }
}
