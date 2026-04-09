package customer.springwebmvc_session04_customer.repository.impl;

import customer.springwebmvc_session04_customer.model.entity.Customer;
import customer.springwebmvc_session04_customer.repository.CustomerRepository;
import org.springframework.stereotype.Repository;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;

@Repository
public class CustomerRepositoryImpl implements CustomerRepository {
    private List<Customer> customers;


    public CustomerRepositoryImpl() {
        customers = new ArrayList<>();
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
        try {
            customers.add(new Customer("c01","Nguyễn Đức Cường",true, sdf.parse("21/12/1995"),"Thuỷ Nguyên - Hải Phòng","0912345678","cuong@gmail.com"));
            customers.add(new Customer("c02","Phạm Khánh Huyền",false, sdf.parse("11/11/1996"),"Ý Yên - Ninh Bình","033456545","huyen@gmail.com"));
            customers.add(new Customer("c03","Ngô Đức Bình",true, sdf.parse("21/07/1998"),"Phổ Yên - Thái Nguyên","0878123467","binh@gmail.com"));
            customers.add(new Customer("c04","Lê Thị Tuyết",false, sdf.parse("15/10/1995"),"Định Hoá - Thái Nguyên","0915343678","tuyet@gmail.com"));
            customers.add(new Customer("c05","Nguyễn Đức Thắng",true, sdf.parse("30/03/1996"),"Nam Trực - Ninh Bình","0912345679","thang@gmail.com"));
        } catch (ParseException e) {
            throw new RuntimeException(e);
        }
    }
    @Override
    public List<Customer> findAll() {
        return customers;
    }

    @Override
    public Customer findById(String id) {
        return customers.stream().filter(c -> c.getCusId().equals(id)).findFirst().orElse(null);
    }
}
