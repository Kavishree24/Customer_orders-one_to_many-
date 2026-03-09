package com.icanio.customer_orders.controller;


import com.icanio.customer_orders.dto.CustomerDTO;
import com.icanio.customer_orders.service.CustomerService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class CustomerController {

    private  final CustomerService customerService;
    @PostMapping("/customer")
    public ResponseEntity<CustomerDTO> add(@RequestBody CustomerDTO dto){
        return  ResponseEntity.status(HttpStatus.CREATED).body(customerService.add(dto));
    }
    @GetMapping("/customer/{id}")
    public ResponseEntity<CustomerDTO> get(@PathVariable UUID id){
        return  ResponseEntity.ok(customerService.get(id));
    }
    @PutMapping("/customer/{id}")
    public ResponseEntity<CustomerDTO> update(@PathVariable UUID id,@RequestBody CustomerDTO dto){
        return  ResponseEntity.ok(customerService.update(id,dto));
    }
    @DeleteMapping("/customer/{id}")
    public ResponseEntity<Void> delete(@PathVariable UUID id){
        customerService.delete(id);
        return  ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }
    @GetMapping("/customer")
    public ResponseEntity<List<CustomerDTO>> getAll(){
        return  ResponseEntity.ok(customerService.getAll());
    }
}
