package com.customerservice.mapper;

import com.customerservice.dto.CustomerDto;
import com.customerservice.dto.MovieDto;
import com.customerservice.entity.Customer;

import java.util.List;

public class EntityDtoMapper {

    public static CustomerDto toDto(Customer customer, List<MovieDto> movies){
        return new CustomerDto(
                customer.getId(),
                customer.getName(),
                customer.getFavoriteGenre(),
                movies
        );
    }

}
