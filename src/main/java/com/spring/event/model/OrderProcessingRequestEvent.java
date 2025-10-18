package com.spring.event.model;

import lombok.Getter;
import lombok.Setter;
import org.springframework.context.ApplicationEvent;

@Getter
@Setter
public class OrderProcessingRequestEvent extends ApplicationEvent {

    private final OrderProcessingRequest orderProcessingRequest;

    public OrderProcessingRequestEvent(Object source,OrderProcessingRequest orderProcessingRequest) {
        super(source);
        this.orderProcessingRequest=orderProcessingRequest;
    }

}
