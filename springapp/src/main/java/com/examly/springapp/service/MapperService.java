package com.examly.springapp.service;

import org.springframework.stereotype.Service;

import com.examly.springapp.model.Feedback;
import com.examly.springapp.model.FeedbackDTO;
import com.examly.springapp.model.Order;
import com.examly.springapp.model.OrderDTO;
import com.examly.springapp.model.Product;
import com.examly.springapp.model.ProductDTO;
import com.examly.springapp.model.User;
import com.examly.springapp.model.UserDTO;


@Service
public class MapperService {

    public Feedback feedbackDTOtoObj(FeedbackDTO dto) {
        Feedback obj = new Feedback();
        obj.setMessage(dto.getMessage());
        obj.setRating(dto.getRating());
        return obj;
    }

    public FeedbackDTO feedbackObjtoDTO(Feedback obj) {
        FeedbackDTO dto = new FeedbackDTO();
        dto.setFeedbackId(obj.getFeedbackId());
        dto.setMessage(obj.getMessage());
        dto.setRating(obj.getRating());
        dto.setUser(userObjtoDTO(obj.getUser()));
        return dto;
    }

    public User userDTOtoObj(UserDTO dto) {
        User obj = new User();
        obj.setUserId(dto.getUserId());
        obj.setUsername(dto.getUsername());
        obj.setEmail(dto.getEmail());
        obj.setMobileNumber(dto.getMobileNumber());
        obj.setPassword(dto.getPassword());
        obj.setUserRole(dto.getUserRole());
        return obj;
    }

    public UserDTO userObjtoDTO(User obj) {
        UserDTO dto = new UserDTO();
        dto.setUserId(obj.getUserId());
        dto.setUsername(obj.getUsername());
        dto.setUserRole(obj.getUserRole());
        dto.setEmail(obj.getEmail());
        dto.setMobileNumber(obj.getMobileNumber());
        return dto;
    }

    public Product productDTOtoObj(ProductDTO dto) {
        Product obj = new Product();
        obj.setProductId(dto.getProductId());
        obj.setName(dto.getName());
        obj.setDescription(dto.getDescription());
        obj.setPrice(dto.getPrice());
        obj.setStock(dto.getStock());
        obj.setCategory(dto.getCategory());
        obj.setPhotoImage(dto.getPhotoImage());
        obj.setCreatedAt(dto.getCreatedAt());
        obj.setUpdatedAt(dto.getUpdatedAt());
        if(dto.getUser() != null)
            obj.setUser(userDTOtoObj(dto.getUser()));
        else
            obj.setUser(null);
        return obj;
    }

    public ProductDTO productObjtoDTO(Product obj) {
        ProductDTO dto = new ProductDTO();
        dto.setProductId(obj.getProductId());
        dto.setName(obj.getName());
        dto.setDescription(obj.getDescription());
        dto.setPrice(obj.getPrice());
        dto.setStock(obj.getStock());
        dto.setCategory(obj.getCategory());
        dto.setPhotoImage(obj.getPhotoImage());
        dto.setCreatedAt(obj.getCreatedAt());
        dto.setUpdatedAt(obj.getUpdatedAt());
        if(obj.getUser() != null)
            dto.setUser(userObjtoDTO(obj.getUser()));
        else 
            dto.setUser(null);
        return dto;
    }

    public Order orderDTOtoObj(OrderDTO dto) {
        Order obj = new Order();
        obj.setOrderId(dto.getOrderId());
        if(dto.getUser() != null)
            obj.setUser(userDTOtoObj(dto.getUser()));
        else
            obj.setUser(null);
        if(dto.getProduct() != null)
            obj.setProduct(dto.getProduct().stream().map(this::productDTOtoObj).toList());
        else
            obj.setProduct(null);
        obj.setShippingAddress(dto.getShippingAddress());
        obj.setTotalAmount(dto.getTotalAmount());
        obj.setQuantity(dto.getQuantity());
        obj.setStatus(dto.getStatus());
        obj.setCreatedAt(dto.getCreatedAt());
        obj.setUpdatedAt(dto.getUpdatedAt());
        return obj;
    }

    public OrderDTO orderObjtoDTO(Order obj) {
        OrderDTO dto = new OrderDTO();
        dto.setOrderId(obj.getOrderId());
        if(obj.getUser() != null)
            dto.setUser(userObjtoDTO(obj.getUser()));
        else
            dto.setUser(null);
        if(obj.getProduct() != null)
            dto.setProduct(obj.getProduct().stream().map(this::productObjtoDTO).toList());
        else
            dto.setProduct(null);
        dto.setShippingAddress(obj.getShippingAddress());
        dto.setTotalAmount(obj.getTotalAmount());
        dto.setQuantity(obj.getQuantity());
        dto.setStatus(obj.getStatus());
        dto.setCreatedAt(obj.getCreatedAt());
        dto.setUpdatedAt(obj.getUpdatedAt());
        return dto;
    }
}
