package com.example.order.api;
import com.example.order.model.CustomerOrder;
import com.example.order.repo.OrderRepository;
import com.example.order.service.OrderService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.Optional;
@RestController @RequestMapping("/api/orders")
public class OrderController {
    private final OrderService orderService; private final OrderRepository repo;
    public OrderController(OrderService orderService, OrderRepository repo) { this.orderService = orderService; this.repo = repo; }
    @PostMapping public ResponseEntity<CustomerOrder> createOrder(@RequestBody CreateOrderRequest req) {
        try { CustomerOrder o = orderService.createOrder(req); return ResponseEntity.status(201).body(o); } catch (IllegalArgumentException ex) { return ResponseEntity.badRequest().build(); }
    }
    @GetMapping("/{id}") public ResponseEntity<CustomerOrder> get(@PathVariable Long id) {
        Optional<CustomerOrder> o = repo.findById(id); return o.map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }
}
