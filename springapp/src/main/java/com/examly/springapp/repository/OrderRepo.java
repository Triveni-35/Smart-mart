package com.examly.springapp.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.examly.springapp.model.Order;
import com.examly.springapp.model.OrderStatus;

@Repository

public interface OrderRepo extends JpaRepository<Order, Long> {

	public List<Order> findByUser_UserId(Long userId);
	public List<Order> findByStatus(OrderStatus status);
	@Query("select orders from Order orders order by orders.createdAt desc")
    public List<Order> findAllOrderByCreatedAt();
}
