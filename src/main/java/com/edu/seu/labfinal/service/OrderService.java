package com.edu.seu.labfinal.service;

import com.edu.seu.labfinal.model.Order;
import com.edu.seu.labfinal.repo.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

@Service
public class OrderService {

    @Autowired
    OrderRepository repository;
    @Cacheable(value = "order",key = "#id")
    public Order getOrder(String id){
        return repository.findById(id).orElseThrow(()->new IllegalArgumentException("Order not found"));}

    @CachePut(value = "order",key = "#id")
    public Order updateOrder(String id,Order order){
         Order o=repository.findById(id).orElseThrow(()->new IllegalArgumentException("Order not found"));
         return repository.save(order);
    }
    @CacheEvict(value = "order",key = "#id")
    public void deleteOrder(String id){
        Order o=repository.findById(id).orElseThrow(()->new IllegalArgumentException("Order not found"));
        repository.delete(o);
    }


}
