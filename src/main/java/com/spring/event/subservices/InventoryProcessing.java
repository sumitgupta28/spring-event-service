package com.spring.event.subservices;

import com.spring.event.model.OrderProcessingRequestEvent;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.event.EventListener;
import org.springframework.core.annotation.Order;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

@Service
@Slf4j
@Order(1)
public class InventoryProcessing {

    @EventListener
    @Async
    public void processOrder(OrderProcessingRequestEvent orderProcessingRequestEvent)
    {
        log.info("InventoryProcessing for Order Id  {} ",orderProcessingRequestEvent.getOrderProcessingRequest().getOrderId());
    }
}
