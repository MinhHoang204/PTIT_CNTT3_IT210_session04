package customer.springwebmvc_session04_customer.bai2;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

@GetMapping("/bai2/menu")
@ResponseBody
public class getMenu(
        @RequestParam(name = "category", required = false, defaultValue = "chay") String category) {

    return "Menu loai: " + category;
}