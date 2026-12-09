package spring_shop_jpa.web;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class PaginatorController {
    protected int size = 5;

    public void setSize(Integer size) {
        if(size !=null && size >= 2 && size <= 11) this.size = size;
    }


}
