package com.example.test.dto;

import com.example.test.entity.CarStatus;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CarResponse {

    private Long id;

    private String model;

    private String brand;

    private Double price;

    private CarStatus status;
}
