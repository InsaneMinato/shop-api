package dev.shop.root.order;

import dev.shop.notFound.NotFoundException;
import org.springframework.web.bind.annotation.*;

@RestController
class OrderController {

    private final OrderRepository orderRepository;

    public OrderController(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    @GetMapping("/orders")
    Iterable<Order> findAll() {
        return orderRepository.findAll();
    }

    @PostMapping("/orders")
    Order newOrder(@RequestBody Order newOrder) {
        return orderRepository.save(newOrder);
    }

    @GetMapping("/orders/{id}")
    Order findOrder(@PathVariable long id) {
        return orderRepository.findById(id);
    }

    @PutMapping("/orders/{id}")
    Order updateOrder(@RequestBody Order newOrder, @PathVariable Long id) {
        Order order = orderRepository.findById(id).orElseThrow(() -> new NotFoundException(id, "Order"));
        order.setDate(newOrder.getDate());
        order.setUser(newOrder.getUser());
        order.setProduct(newOrder.getProduct());
        return orderRepository.save(order);

    }

    @DeleteMapping("/orders/{id}")
    void deleteOrder(@PathVariable Long id) {
        orderRepository.deleteById(id);
    }
}