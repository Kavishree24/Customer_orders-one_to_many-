package com.icanio.customer_orders.dto;

import com.icanio.customer_orders.entity.OrderEntity;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CustomerDTO {


    private UUID id;
    private String customerName;
    private String phoneNumber;
    private String email;
    private List<OrderEntity> orders;

}
