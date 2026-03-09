package com.icanio.customer_orders.mapper;

import com.icanio.customer_orders.dto.CustomerDTO;
import com.icanio.customer_orders.entity.CustomerEntity;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class CustomerMapper {
    private final ModelMapper modelMapper;

    public CustomerEntity dtoToEntity(CustomerDTO dto){
        return modelMapper.map(dto, CustomerEntity.class);
    }

    public CustomerDTO entityToDto(CustomerEntity entity){
        return modelMapper.map(entity, CustomerDTO.class);
    }


}
