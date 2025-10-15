package com.example.order.api;
import java.util.List;

public class CreateOrderRequest {
    private String customerEmail;
    private List<LineItem> items;

    public String getCustomerEmail() { return customerEmail; }
    public void setCustomerEmail(String email) { this.customerEmail = email; }

    public List<LineItem> getItems() { return items; }
    public void setItems(List<LineItem> items) { this.items = items; }

    public static class LineItem {
        private Long productId;
        private int quantity;

        public Long getProductId() { return productId; }
        public void setProductId(Long id) { this.productId = id; }
        public int getQuantity() { return quantity; }
        public void setQuantity(int q) { this.quantity = q; }
    }
}