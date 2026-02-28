package business;

import dataAccess.CustomerDao;
import entities.Customer;

public class CustomerManager {
    private CustomerDao customerDao;
    public CustomerManager(CustomerDao customerDao) {
        this.customerDao = customerDao;
    }
    public void add(Customer customer)throws Exception{
        if(customer.getCustomerNo() == null){
            throw new Exception("Hata: Musteri numarasi bos birakilamaz.");
        }
        if(customer.getCustomerNo().length() < 3 ){
            throw new Exception("Hata: Musteri numarasi en az 3 haneli olamalidir.");
        }
        if(customer.getId() <= 0 ){
            throw  new Exception("Hata: Gecerli bir musteri ID'si girilmelidir.");
        }
        customerDao.add(customer);
    }


}
