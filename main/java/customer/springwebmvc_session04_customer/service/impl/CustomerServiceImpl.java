package customer.springwebmvc_session04_customer.service.impl;

import customer.springwebmvc_session04_customer.model.entity.Customer;
import customer.springwebmvc_session04_customer.repository.CustomerRepository;
import customer.springwebmvc_session04_customer.service.CustomerService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CustomerServiceImpl implements CustomerService {
    private CustomerRepository customerRepository;

    public CustomerServiceImpl(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    @Override
    public Customer getCustomerById(String id) {
        return customerRepository.findById(id);
    }

    @Override
    public List<Customer> getCustomers() {
        return customerRepository.findAll();
    }
}
