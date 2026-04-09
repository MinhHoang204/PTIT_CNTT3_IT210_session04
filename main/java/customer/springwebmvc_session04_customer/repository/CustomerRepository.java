package customer.springwebmvc_session04_customer.repository;

import customer.springwebmvc_session04_customer.model.entity.Customer;

import java.util.List;

public interface CustomerRepository {
    List<Customer> findAll();
    Customer findById(String id);
}
