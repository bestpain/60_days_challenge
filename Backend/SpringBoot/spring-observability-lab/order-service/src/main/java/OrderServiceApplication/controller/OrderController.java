package OrderServiceApplication.controller;


import OrderServiceApplication.service.OrderService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/orders")
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @GetMapping
    public String getOrder() {

        return orderService.getOrder();
    }

    @PostMapping
    public String createOrder() {

        return orderService.createOrder();
    }

    @GetMapping("/slow")
    public String slow() {

        return orderService.slowOperation();
    }

    @GetMapping("/error")
    public String error() {

        return orderService.failOperation();
    }
}