package com.icanio.customer_orders.entity;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.UUID;
@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "customerDetails")
public class CustomerEntity {
    @Id
    @GeneratedValue
    private UUID id;
    private String customerName;
    private String phoneNumber;
    private String email;
    @OneToMany(mappedBy = "customer",cascade = CascadeType.ALL)
    @JsonManagedReference
    private List<OrderEntity> orders;

}
