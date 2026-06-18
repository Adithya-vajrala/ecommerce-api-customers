package com.java.spring.ecommerce.dto.responceDto;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class CustomerRespoanceDto {
    private int id;
    private String name;
    private String email;
    private String phone;
}
