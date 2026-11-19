package dev.shop.root.order;

import dev.shop.notFound.NotFoundException;
import dev.shop.root.user.User;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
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
    ResponseEntity<Object> newOrder(@RequestBody Order newOrder) {
        if(orderRepository.findByUser(newOrder.getUser()) != null) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body("Order already exists");
        }
        orderRepository.save(newOrder);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @GetMapping("/orders/{id}")
    ResponseEntity<Object> findOrder(@PathVariable long id) {
        Order order = orderRepository.findById(id);
        if (order != null) {
            return ResponseEntity.ok().body(order);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @PutMapping("/orders/{id}")
    ResponseEntity<Object> updateOrder(@RequestBody Order newOrder, @PathVariable Long id) {
        Order order = orderRepository.findById(id).orElse(null);
        if (order != null) {
            order.setDate(newOrder.getDate());
            order.setUser(newOrder.getUser());
            order.setProduct(newOrder.getProduct());
            orderRepository.save(order);
            return ResponseEntity.ok().build();
        }
        return ResponseEntity.notFound().build();

    }

    @DeleteMapping("/orders/{id}")
    ResponseEntity<Object> deleteOrder(@PathVariable Long id) {
        if(orderRepository.findById(id).orElse(null) == null){
            return ResponseEntity.notFound().build();
        }
        orderRepository.deleteById(id);
        return ResponseEntity.ok().build();
    }
}