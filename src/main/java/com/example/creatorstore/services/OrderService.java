package com.example.creatorstore.services;

import com.example.creatorstore.dto.OrderItemRequest;
import com.example.creatorstore.dto.OrderRequest;
import com.example.creatorstore.entities.Order;
import com.example.creatorstore.entities.OrderItem;
import com.example.creatorstore.entities.Product;
import com.example.creatorstore.exceptions.OrderNotFoundException;
import com.example.creatorstore.exceptions.ProductNotFoundException;
import com.example.creatorstore.repositories.OrderRepository;
import com.example.creatorstore.repositories.ProductRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderService {
    private final OrderRepository orderRepository;
    private final ProductRepository productRepository;

    @Transactional
    public Order placeOrder(OrderRequest orderRequest) {
        List<OrderItem> orderItemList = new ArrayList<>();
        BigDecimal totalPrice = BigDecimal.ZERO;
        Order order = new Order();
        order.setCustomerName(orderRequest.getCustomerName());
        order.setCustomerEmail(orderRequest.getCustomerEmail());
        order.setStatus("Pending");

        for(OrderItemRequest orderItemRequest : orderRequest.getItems()) {
            Product product = productRepository.findById(orderItemRequest.getProductId()).orElseThrow(() -> new ProductNotFoundException(orderItemRequest.getProductId()));

            //stock check
            if(product.getStockQuantity() < orderItemRequest.getQuantity()) {
                throw  new RuntimeException("Stock is not available");
            }

            //set individual price
            BigDecimal priceOfItem = product.getPrice().multiply(BigDecimal.valueOf(orderItemRequest.getQuantity()));

            //add on
            totalPrice = totalPrice.add(priceOfItem);

            //update stock quantity
            product.setStockQuantity(product.getStockQuantity() - orderItemRequest.getQuantity());

            productRepository.save(product);

            //builder patter to make obj
            OrderItem orderItem = OrderItem.builder()
                    .order(order)
                    .product(product)
                    .quantity(orderItemRequest.getQuantity())
                    .priceAtPurchase(product.getPrice())
                    .build();

            orderItemList.add(orderItem);
        }

        order.setOrderItems(orderItemList);
        order.setTotalPrice(totalPrice);
        return orderRepository.save(order);

    }

    @Transactional
    public  void cancelOrder(Long id) {
        //fetching existing order
        Order existOrder = orderRepository.findById(id).orElseThrow(()->new OrderNotFoundException(id));

        //updating stock of the product
        for(OrderItem item : existOrder.getOrderItems()) {
            Product product =  item.getProduct();
            product.setStockQuantity(product.getStockQuantity() + item.getQuantity());
            productRepository.save(product);
        }

        orderRepository.delete(existOrder);
    }

    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }

    public Order getOrderById(Long id) {
        return orderRepository.findById(id).orElseThrow(()->new OrderNotFoundException(id));
    }
}
