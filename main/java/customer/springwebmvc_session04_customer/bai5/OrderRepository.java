package customer.springwebmvc_session04_customer.bai5;
import org.springframework.stereotype.Repository;

@Repository
public class OrderRepository {
    public String findById(Long id) {
        return "Thong tin don hang " + id;
    }

    public String save() {
        return "Da tao don hang moi";
    }

    public String deleteById(Long id) {
        return "Da huy don hang " + id;
    }
}