package com.examly.springapp.service;
import java.util.List;

import com.examly.springapp.model.OrderDTO;
import com.examly.springapp.model.OrderStatus;

public interface OrderService {
  
    OrderDTO addOrder(OrderDTO order);
    void deleteOrder(Long orderId);
    OrderDTO getOrderById(Long orderId);
    List<OrderDTO> getOrdersByStatus(OrderStatus status);
    List<OrderDTO> getAllOrders();
    List<OrderDTO> getOrdersByUserId(Long userId);
}