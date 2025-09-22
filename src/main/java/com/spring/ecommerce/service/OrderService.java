package com.spring.ecommerce.service;

import com.spring.ecommerce.model.Order;
import com.spring.ecommerce.model.OrderItem;
import com.spring.ecommerce.model.Product;
import com.spring.ecommerce.model.dto.OrderRequest;
import com.spring.ecommerce.model.dto.OrderRequestItems;
import com.spring.ecommerce.model.dto.OrderResponse;
import com.spring.ecommerce.model.dto.OrderResponseItems;
import com.spring.ecommerce.repo.OrderRepo;
import com.spring.ecommerce.repo.ProductRepo;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;


@Slf4j
@Service
public class OrderService {
    @Autowired
    ProductRepo productRepo;
    @Autowired
    OrderRepo orderRepo;

    // Receiving order request from front end transforming the data to map entities in db (order, orderItem) and saving data in DB
    public Optional<OrderResponse> placeOrder(OrderRequest orderRequest) {

        Order order = new Order();
        List<OrderItem> items = new ArrayList<>();

        String orderId = "ORD" + UUID.randomUUID().toString().substring(0, 8);
        order.setOrderId(orderId);
        order.setCustomerName(orderRequest.customerName());
        order.setCustomerEmail(orderRequest.customerEmail());
        order.setStatus("PLACED");
        order.setOrderDate(LocalDate.now());

        for(OrderRequestItems item : orderRequest.items()){
            Product product = productRepo.findById(item.productId())
                    .orElseThrow(() -> new RuntimeException("Product not found"));

            product.setStockQuantity(product.getStockQuantity() - item.quantity());
            productRepo.save(product);

            OrderItem orderItem = OrderItem.builder()
                    .product(product)
                    .quantity(item.quantity())
                    .totalPrice(product.getPrice().multiply(BigDecimal.valueOf(item.quantity())))
                    .order(order)
                    .build();
            items.add(orderItem);
        }
        order.setItems(items);
        Order savedOrder = orderRepo.save(order);

        List<OrderResponseItems> responses = new ArrayList<>();
        for(OrderItem item : savedOrder.getItems()){
            OrderResponseItems orderResponseItems = new OrderResponseItems(
                    item.getProduct().getName(),
                    item.getQuantity(),
                    item.getTotalPrice());
            responses.add(orderResponseItems);
        }


        OrderResponse orderResponse = new OrderResponse(
                savedOrder.getOrderId(),
                savedOrder.getCustomerName(),
                savedOrder.getCustomerEmail(),
                savedOrder.getStatus(),
                savedOrder.getOrderDate(),
                responses
                );
        return Optional.of(orderResponse);
    }


    // Returning order response after retrieving data from bd and converting the data in order response format
    public Optional<List<OrderResponse>> getAllOrderResponses() {

        List<OrderResponse> orderResponses = new ArrayList<>();
        List<Order> orders = orderRepo.findAll();
        if(!orders.isEmpty()){

            for(Order order : orders){
                List<OrderResponseItems> items = new ArrayList<>();
                for(OrderItem item : order.getItems()){
                    OrderResponseItems orderResponseItems = new OrderResponseItems(
                            item.getProduct().getName(),
                            item.getQuantity(),
                            item.getTotalPrice()

                    );
                    items.add(orderResponseItems);
                }
                OrderResponse orderResponse = new OrderResponse(
                        order.getOrderId(),
                        order.getCustomerName(),
                        order.getCustomerEmail(),
                        order.getStatus(),
                        order.getOrderDate(),
                        items
                );
                orderResponses.add(orderResponse);
            }
            return Optional.of(orderResponses);
        }
        return Optional.empty();
    }
}
