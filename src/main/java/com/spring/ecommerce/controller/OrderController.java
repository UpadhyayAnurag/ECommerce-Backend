package com.spring.ecommerce.controller;

import com.spring.ecommerce.model.dto.OrderRequest;
import com.spring.ecommerce.model.dto.OrderResponse;
import com.spring.ecommerce.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "http://localhost:5173")
public class OrderController {

    @Autowired
    private OrderService orderService;

    // Endpoint for handling order request
    @PostMapping("/orders/place")
    public ResponseEntity<OrderResponse> placeOrder(@RequestBody OrderRequest orderRequest){
        Optional<OrderResponse> orderResponse = orderService.placeOrder(orderRequest);
        if(orderResponse.isEmpty()){
            return null;
        }
        else{
            return ResponseEntity.ok(orderResponse.get());
        }
    }

    // Endpoint for handling order responses
    @GetMapping("/orders")
    public ResponseEntity<Optional<List<OrderResponse>>> getAllOrderResponses(){
        Optional<List<OrderResponse>> orderResponses = orderService.getAllOrderResponses();
        if(orderResponses.isEmpty()){
            return null;
        }
        else{
            return new ResponseEntity<>(orderResponses, HttpStatus.OK);
        }
    }
}
