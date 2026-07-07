package com.example.dream_shop.services.Order;

import com.example.dream_shop.Dto.OrderDto;
import com.example.dream_shop.model.Order;

import java.util.List;

public interface IOrderService {
    Order placeOrder(Long userId);
    OrderDto getOrder(Long orderId);

    List<OrderDto> getUserOrders(Long userId);

    OrderDto ConvertToDto(Order order);
}