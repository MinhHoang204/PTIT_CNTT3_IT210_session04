package customer.springwebmvc_session04_customer.controller;

import customer.springwebmvc_session04_customer.service.CustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping({"/","/customers"})
public class CustomerController {
    private CustomerService customerService;

    public CustomerController(CustomerService customerService) {
        this.customerService = customerService;
    }

    @GetMapping
    public String home(Model model) {
        model.addAttribute("customers", customerService.getCustomers());
        return "customer/list-customers";
    }

    @GetMapping("/{cusId}")
    public String detalCustomer(@PathVariable("cusId")String cusId, Model model) {
        model.addAttribute("customer", customerService.getCustomerById(cusId));
        return "customer/detail-customer";
    }
}
