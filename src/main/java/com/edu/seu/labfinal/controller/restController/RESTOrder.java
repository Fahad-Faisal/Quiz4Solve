package com.edu.seu.labfinal.controller.restController;

import com.edu.seu.labfinal.model.Order;
import com.edu.seu.labfinal.repo.OrderRepository;
import com.edu.seu.labfinal.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
public class RESTOrder {
    @Autowired
    private OrderRepository repository;
    @Autowired
    OrderService service;
    @GetMapping("/orders/{id}")
    public ResponseEntity<?>getOrder(@PathVariable String id){
        return ResponseEntity.ok(repository.findById(id).orElseThrow(()->new IllegalArgumentException("Order not found")));
    }

    @PostMapping("/orders")
    public ResponseEntity<?>createOrder(@RequestBody Order order){
        return ResponseEntity.status(HttpStatus.CREATED).body(repository.save(order));
    }
    @PutMapping("/orders/{id}")
    public ResponseEntity<?>updateOrder(@PathVariable String id,@RequestBody Order order){

        return ResponseEntity.ok(service.updateOrder(id,order));
    }
    @DeleteMapping("/orders/delete/{id}")
    public ResponseEntity<?>deleteOrder(@PathVariable String  id){
        service.deleteOrder(id);
        return ResponseEntity.noContent().build();
    }
    @GetMapping("/orders/revenue")
    public Integer getRevenue(){
        return repository.getThisMonthsRevenue();
    }
    @GetMapping("orders/totalcount")
    public Long totalCount(){
        return repository.countOrdersToday();
    }
}
