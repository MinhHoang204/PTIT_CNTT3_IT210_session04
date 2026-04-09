package customer.springwebmvc_session04_customer.service;

import customer.springwebmvc_session04_customer.model.entity.Customer;

import java.util.List;

public interface CustomerService {
    List<Customer> getCustomers();
    Customer getCustomerById(String id);
}
