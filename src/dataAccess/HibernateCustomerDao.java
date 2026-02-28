package dataAccess;

import entities.Customer;

public class HibernateCustomerDao implements CustomerDao{
    @Override
    public void add(Customer customer) {
        System.out.println("Hibernate ile veritabanına eklendi " + customer.getCustomerNo());
    }
}
