package com.spring.event.controller;

import com.spring.event.model.OrderProcessingRequest;
import com.spring.event.model.OrderProcessingResponse;
import com.spring.event.service.OrderProcessingService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/order/v1")
@RequiredArgsConstructor
public class OrderProcessingController {

    private final OrderProcessingService orderProcessingService;
    @PostMapping("/processOrder")
    public ResponseEntity<OrderProcessingResponse> processOrder(@RequestBody OrderProcessingRequest orderProcessingRequest)
    {
        OrderProcessingResponse orderProcessingResponse= orderProcessingService.processOrder(orderProcessingRequest);
        return ResponseEntity.ok(orderProcessingResponse);
    }
}
