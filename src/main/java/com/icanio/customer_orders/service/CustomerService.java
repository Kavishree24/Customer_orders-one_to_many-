package com.icanio.customer_orders.service;


import com.icanio.customer_orders.dto.CustomerDTO;
import com.icanio.customer_orders.entity.CustomerEntity;
import com.icanio.customer_orders.entity.OrderEntity;
import com.icanio.customer_orders.mapper.CustomerMapper;
import com.icanio.customer_orders.repository.CustomerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class CustomerService {

    private  final CustomerRepository customerRepository;
    private final CustomerMapper customerMapper;


    public CustomerDTO add(CustomerDTO customerDTO){
        CustomerEntity customerEntity = customerMapper.dtoToEntity(customerDTO);

        if (customerEntity.getOrders() != null) {
            for (OrderEntity order : customerEntity.getOrders()) {
                order.setCustomer(customerEntity);
            }

        }
        CustomerEntity savedEntity = customerRepository.save(customerEntity);
        return customerMapper.entityToDto(savedEntity);
    }

    public CustomerDTO update(UUID id, CustomerDTO customerDTO){
        CustomerEntity customerEntity = customerRepository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,"Id not found"));
        customerEntity.setCustomerName(customerDTO.getCustomerName());
        customerEntity.setEmail(customerDTO.getEmail());
        customerEntity.setPhoneNumber(customerDTO.getPhoneNumber());
        CustomerEntity savedEntity = customerRepository.save(customerEntity);
        return customerMapper.entityToDto(savedEntity);

    }

    public CustomerDTO get(UUID id){
        CustomerEntity customerEntity = customerRepository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,"Id not found"));
        return customerMapper.entityToDto(customerEntity);
    }

    public void delete(UUID id){
        CustomerEntity customerEntity = customerRepository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,"Id not found"));
        customerRepository.delete(customerEntity);
    }

    public List<CustomerDTO> getAll(){
        List<CustomerEntity> customerEntities = customerRepository.findAll();
        List<CustomerDTO> customerDTOS = new ArrayList<>();

        for(CustomerEntity customerEntity : customerEntities){
            CustomerDTO customerDTO = customerMapper.entityToDto(customerEntity);
            customerDTOS.add(customerDTO);
        }
        return customerDTOS;
    }
}
