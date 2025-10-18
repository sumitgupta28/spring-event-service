package com.spring.event.model;


import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class OrderProcessingResponse {

    private String orderId;
    private String orderStatus;
}
