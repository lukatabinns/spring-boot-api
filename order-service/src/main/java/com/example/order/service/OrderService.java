package com.example.order.service;
import com.example.order.api.ProductDto;
import com.example.order.api.CreateOrderRequest;
import com.example.order.model.CustomerOrder;
import com.example.order.model.OrderItem;
import com.example.order.repo.OrderRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.beans.factory.annotation.Value;
import java.time.Instant;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

@Service
public class OrderService {

    private final OrderRepository repo;
    private final WebClient webClient;
    public OrderService(OrderRepository repo, WebClient.Builder webClientBuilder,
                        @Value("${PRODUCT_SERVICE_URL:http://localhost:8081/api/products}") String productServiceUrl) {
        this.repo = repo;
        this.webClient = webClientBuilder.baseUrl(productServiceUrl).build();
    }

    public CustomerOrder createOrder(CreateOrderRequest req) {
        List<OrderItem> items = new ArrayList<>();
        double total = 0.0;

        for (CreateOrderRequest.LineItem li : req.getItems()) {

            ProductDto p = fetchProduct(li.getProductId());

            if (p == null) {
                throw new IllegalArgumentException("Invalid product: " + li.getProductId());
            }

            if (p.getStock() < li.getQuantity()) {
                throw new IllegalArgumentException("Out of stock: " + p.getId());
            }

            // Use default constructor + setters instead of custom constructor
            OrderItem oi = new OrderItem();
            oi.setProductId(p.getId());
            oi.setSku(p.getSku());
            oi.setName(p.getName());
            oi.setQuantity(li.getQuantity());
            oi.setPrice(p.getPrice());

            total += p.getPrice() * li.getQuantity();
            items.add(oi);
        }

        CustomerOrder order = new CustomerOrder();
        order.setCustomerEmail(req.getCustomerEmail());
        order.setTotal(total);
        order.setItems(items);

        return repo.save(order);
    }

    private ProductDto fetchProduct(Long productId) {
        try {
            return webClient.get().uri("/{id}", productId).retrieve().bodyToMono(ProductDto.class).block(Duration.ofSeconds(3));
        } catch (Exception e) { return null; }
    }
}
