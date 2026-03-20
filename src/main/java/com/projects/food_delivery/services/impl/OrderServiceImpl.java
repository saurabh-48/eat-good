package com.projects.food_delivery.services.impl;

import com.projects.food_delivery.entities.requests.OrderRequest;
import com.projects.food_delivery.models.MenuItem;
import com.projects.food_delivery.models.Order;
import com.projects.food_delivery.models.OrderItem;
import com.projects.food_delivery.models.User;
import com.projects.food_delivery.repositories.MenuItemRepository;
import com.projects.food_delivery.repositories.OrderItemRepository;
import com.projects.food_delivery.repositories.OrderRepository;
import com.projects.food_delivery.repositories.UserRepository;
import com.projects.food_delivery.services.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;
import java.util.Optional;

@Service
public class OrderServiceImpl implements OrderService {

    @Autowired
    MenuItemRepository menuItemRepository;

    @Autowired
    UserRepository userRepository;

    @Autowired
    OrderRepository orderRepository;

    @Autowired
    OrderItemRepository orderItemRepository;

    @Override
    public ResponseEntity<Order> createOrder(List<OrderRequest> orderRequest, Integer userId) {
        try {
            Order order = new Order();
            if(orderRequest != null) {
                Optional<MenuItem> foodItem = menuItemRepository.findById(orderRequest.get(0).getMenuItemId());
                Optional<User> user = userRepository.findById(userId);
                order.setOrderDate(new Date());
                order.setStatus("order_placed");
                order.setRestaurant(foodItem.get().getRestaurant());
                order.setUser(user.orElse(null));
                Order createdOrder = orderRepository.save(order);
                Double totalOrderAmount = 0.0;
                for (OrderRequest item: orderRequest){
                    OrderItem orderItem = new OrderItem();
                    Optional<MenuItem> menuItem = menuItemRepository.findById(item.getMenuItemId());
                    totalOrderAmount = totalOrderAmount + menuItem.get().getPrice() * item.getQuantity();
                    orderItem.setOrder(createdOrder);
                    orderItem.setMenuItem(menuItem.orElse(null));
                    orderItem.setItemName(menuItem.get().getName());
                    orderItem.setQuantity(item.getQuantity());
                    orderItemRepository.save(orderItem);
                }
                createdOrder.setTotalAmount(totalOrderAmount);
                orderRepository.save(createdOrder);
                return new ResponseEntity<>(order, HttpStatus.OK);
            }
            return null;
        }catch(Exception e){
            return new ResponseEntity<>((HttpHeaders) null, HttpStatus.BAD_REQUEST) ;
        }
    }
}
