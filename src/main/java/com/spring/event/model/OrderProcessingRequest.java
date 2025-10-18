package com.spring.event.model;

import lombok.Data;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

@Data
@RequiredArgsConstructor
@Getter
@Setter
public class OrderProcessingRequest {

    private String orderId;
    private String itemName;
    private Integer quantity;
    private Double price;

}
