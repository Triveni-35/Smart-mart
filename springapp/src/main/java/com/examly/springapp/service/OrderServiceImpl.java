package com.examly.springapp.service;

import com.examly.springapp.exception.OrderAlreadyDeliveredException;
import com.examly.springapp.exception.OrderNotFoundException;
import com.examly.springapp.exception.ProductOutOfStockException;
import com.examly.springapp.exception.UserNotFoundException;
import com.examly.springapp.model.Order;
import com.examly.springapp.model.OrderDTO;
import com.examly.springapp.model.OrderStatus;
import com.examly.springapp.model.Product;
import com.examly.springapp.model.User;
import com.examly.springapp.repository.OrderRepo;
import com.examly.springapp.repository.ProductRepo;
import com.examly.springapp.repository.UserRepo;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {

    private final OrderRepo orderRepository;
    private final ProductRepo productRepository;
    private final UserRepo userRepository;
    private final MapperService mapper;

    @Override
    @Transactional
    public OrderDTO addOrder(OrderDTO order) {

        User user = userRepository.findById(order.getUser().getUserId())
                .orElseThrow(() -> new UserNotFoundException("User not found"));

        Order dbObj = mapper.orderDTOtoObj(order);
        Map<Product, Integer> productQuantities = getProductQuantities(dbObj.getProduct());
        int totalQuantity = 0;
        double totalbill = 0.0;
        for (Map.Entry<Product, Integer> entry : productQuantities.entrySet()) {
            Product product = entry.getKey();
            int requiredQuantity = entry.getValue();
            if (product.getStock() < requiredQuantity) {
                throw new ProductOutOfStockException("Product " + product.getName() + " is out of stock.");
            }
            product.setStock(product.getStock() - requiredQuantity);
            productRepository.save(product);
            totalbill += product.getPrice() * requiredQuantity;
            totalQuantity += requiredQuantity;
        }
        
        dbObj.setQuantity(totalQuantity);
        dbObj.setTotalAmount(totalbill);
        dbObj.setStatus(OrderStatus.ACCEPTED);
        dbObj.setUser(user);
        orderRepository.save(dbObj);
        return mapper.orderObjtoDTO(dbObj);
    }

    private Map<Product, Integer> getProductQuantities(List<Product> products) {
        Map<Product, Integer> productCount = new HashMap<>();
        for (Product product : products) {
            Product existingProduct = productRepository.findById(product.getProductId()).orElse(null);
            productCount.put(existingProduct, productCount.getOrDefault(existingProduct, 0) + 1);
        }
        return productCount;
    }

    @Override
    public void deleteOrder(Long orderId) {
        Order order = orderRepository.findById(orderId)
            .orElseThrow(() -> new OrderNotFoundException("Order not found"));
    
        userRepository.findById(order.getUser().getUserId())
            .orElseThrow(() -> new UserNotFoundException("User not found"));
        if(order.getStatus() == OrderStatus.DELIVERED){
                throw new OrderAlreadyDeliveredException("Order already delivered, Cannot restore the stock now");
            }
        Map<Product, Integer> quantities = getProductQuantities(order.getProduct());
        for (Map.Entry<Product, Integer> entry : quantities.entrySet()) {
            Product product = entry.getKey();
            product.setStock(product.getStock() + entry.getValue());
            productRepository.save(product);
        }
    
        //  changing status to CANCELLED
        order.setStatus(OrderStatus.CANCELLED);
        orderRepository.save(order);
    }
    
    @Override
    public OrderDTO getOrderById(Long orderId) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new OrderNotFoundException("Order with ID " + orderId + " not found"));
        return mapper.orderObjtoDTO(order);
    }

    @Override
    public List<OrderDTO> getOrdersByStatus(OrderStatus status) {
        return orderRepository.findByStatus(status).stream().map(mapper::orderObjtoDTO).toList();
    }

    @Override
    public List<OrderDTO> getAllOrders() {
        return orderRepository.findAllOrderByCreatedAt().stream().map(mapper::orderObjtoDTO).toList();
    }


    @Override
    public List<OrderDTO> getOrdersByUserId(Long userId) {
        userRepository.findById(userId).orElseThrow(() -> new UserNotFoundException("User not found"));

        return orderRepository.findByUser_UserId(userId).stream().map(mapper::orderObjtoDTO).toList();
    }

    public OrderDTO updateOrder(Long id, OrderDTO order) {
        Order existingOrder = orderRepository.findById(id).orElse(null);
        if (existingOrder == null) {
            throw new OrderNotFoundException("Order with ID " + id + " not found");
        }
        if(existingOrder.getStatus() == OrderStatus.DELIVERED){
            throw new OrderAlreadyDeliveredException("Order already delivered, Cannot change status");
        }
    
        existingOrder.setStatus(order.getStatus());
        orderRepository.save(existingOrder);
        return mapper.orderObjtoDTO(existingOrder);
    }

    
}