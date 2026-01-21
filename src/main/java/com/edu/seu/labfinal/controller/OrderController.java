package com.edu.seu.labfinal.controller;

import com.edu.seu.labfinal.model.Order;
import com.edu.seu.labfinal.repo.OrderRepository;
import com.edu.seu.labfinal.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class OrderController {

    @Autowired
    private OrderService orderService;@Autowired
    private OrderRepository repository;
    @GetMapping("/")
    public String getUI(){
        return "ui";
    }

    @GetMapping("/revenue")
    public String getRevenue(Model model){
        Integer rev= repository.getThisMonthsRevenue();
        model.addAttribute("revenue",rev);
        return "ui";
    }@GetMapping("/total-order")
    public String getTotalOrder(Model model){
        Integer rev= repository.getThisMonthsRevenue();
        model.addAttribute("total_order",repository.countOrdersToday());
        return "ui";
    }

    @PostMapping("/place-order")
    public String placeOrder(@ModelAttribute Order order){
        repository.save(order);
        return "ui";
    }
}
