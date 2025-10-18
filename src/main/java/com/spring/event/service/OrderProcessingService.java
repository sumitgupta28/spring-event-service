package com.spring.event.service;

import com.spring.event.model.OrderProcessingRequest;
import com.spring.event.model.OrderProcessingRequestEvent;
import com.spring.event.model.OrderProcessingResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;

@Service
@Slf4j
@RequiredArgsConstructor
public class OrderProcessingService {

    private final ApplicationEventPublisher applicationEventPublisher;

    public OrderProcessingResponse processOrder(OrderProcessingRequest orderProcessingRequest)
    {
      log.info("Start Processing Order {} ",orderProcessingRequest.getOrderId());
      log.info("Complete Processing Order {} ",orderProcessingRequest.getOrderId());
      applicationEventPublisher.publishEvent(new OrderProcessingRequestEvent(this,orderProcessingRequest));
      return OrderProcessingResponse.builder().orderId(orderProcessingRequest.getOrderId()).orderStatus("Successful").build();
    }

}
