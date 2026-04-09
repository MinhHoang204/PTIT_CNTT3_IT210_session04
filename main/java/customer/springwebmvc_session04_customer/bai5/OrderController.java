package customer.springwebmvc_session04_customer.bai5;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/bai5/orders")
public class OrderController {

    private final OrderService orderService;

    @Autowired
    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @GetMapping("/{id}")
    @ResponseBody
    public String getOrder(@PathVariable String id) {
        try {
            Long orderId = Long.parseLong(id);
            return orderService.getOrder(orderId);
        } catch (NumberFormatException e) {
            return "ID don hang phai la mot so";
        }
    }

    @PostMapping
    @ResponseBody
    public String createOrder() {
        return orderService.createOrder();
    }

    @DeleteMapping("/{id}")
    @ResponseBody
    public String deleteOrder(@PathVariable Long id) {
        return orderService.deleteOrder(id);
    }
}