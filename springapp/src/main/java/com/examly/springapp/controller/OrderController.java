package com.examly.springapp.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.examly.springapp.model.OrderDTO;
import com.examly.springapp.model.OrderStatus;
import com.examly.springapp.service.OrderServiceImpl;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
@Slf4j
public class OrderController {

    private final OrderServiceImpl orderService;

    @PreAuthorize("hasAnyRole('USER')")
    @PostMapping
    public ResponseEntity<OrderDTO> addOrder(@Valid @RequestBody OrderDTO order) {
        log.info("Attempting to add order: {}", order);
        OrderDTO createdOrder = orderService.addOrder(order);
        log.info("Order created successfully: {}", createdOrder);
        return ResponseEntity.status(200).body(createdOrder);
    }

    @PreAuthorize("hasAnyRole('ADMIN', 'USER')")
    @GetMapping("/{id}")
    public ResponseEntity<OrderDTO> getOrderById(@PathVariable Long id) {
        log.info("Fetching order with ID: {}", id);
        OrderDTO order = orderService.getOrderById(id);
        if (order != null) {
            log.info("Order found: {}", order);
            return ResponseEntity.ok(order);
        } else {
            log.error("Order with ID {} not found", id);
            return ResponseEntity.notFound().build();
        }
    }

    @PreAuthorize("hasAnyRole('ADMIN', 'USER')")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteOrder(@PathVariable Long id) {
        log.info("Deleting order with ID: {}", id);
        orderService.deleteOrder(id);
        log.info("Order with ID {} deleted successfully", id);
        return ResponseEntity.status(200).body(null);
    }

    @PreAuthorize("hasAnyRole('ADMIN')")
    @GetMapping
    public ResponseEntity<List<OrderDTO>> getAllOrders() {
        log.info("Fetching all orders");
        List<OrderDTO> orders = orderService.getAllOrders();
        log.info("Found {} orders", orders.size());
        return ResponseEntity.ok(orders);
    }

    @PreAuthorize("hasAnyRole('USER')")
    @GetMapping("/user/{userId}")
    public ResponseEntity<List<OrderDTO>> getOrdersByUserId(@PathVariable Long userId) {
        log.info("Fetching orders for user ID: {}", userId);
        List<OrderDTO> orders = orderService.getOrdersByUserId(userId);
        log.info("Found {} orders for user ID {}", orders.size(), userId);
        return ResponseEntity.ok(orders);
    }

    @PreAuthorize("hasAnyRole('ADMIN', 'USER')")
    @GetMapping("/status/{status}")
    public ResponseEntity<List<OrderDTO>> getOrdersByStatus(@PathVariable OrderStatus status) {
        log.info("Fetching orders with status: {}", status);
        List<OrderDTO> orders = orderService.getOrdersByStatus(status);
        log.info("Found {} orders with status {}", orders.size(), status);
        return ResponseEntity.ok(orders);
    }

    @PreAuthorize("hasAnyRole('ADMIN')")
    @PutMapping("/{id}")
    public ResponseEntity<OrderDTO> updateOrder(@PathVariable Long id, @Valid @RequestBody OrderDTO order) {
        log.info("Updating order with ID: {}", id);
        order = orderService.updateOrder(id, order);
        return ResponseEntity.status(200).body(order);
    }
}
