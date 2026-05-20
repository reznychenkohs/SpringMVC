import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/orders")
public class OrderController {
    private final OrderRepository orderRepository = new OrderRepository();

    @PostMapping
    public void addOrder(@RequestBody Order order) {
        orderRepository.addOrder(order);
    }

    @GetMapping("/{id}")
    public Order getOrderById(@PathVariable int id){
        return orderRepository.getOrderById(id);
    }

    @GetMapping
    public List<Order> getAllOrders(){
        return orderRepository.getAllOrders();
    }
}