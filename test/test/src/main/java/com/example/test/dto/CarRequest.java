package com.example.test.dto;

import com.example.test.entity.CarStatus;
import jakarta.validation.constraints.*;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CarRequest {

    @NotBlank(message = "Model không được để trống")
    private String model;

    @NotBlank(message = "Brand không được để trống")
    private String brand;

    @NotNull(message = "Price không được để trống")
    @Positive(message = "Price phải lớn hơn 0")
    private Double price;

    private CarStatus status;
}
