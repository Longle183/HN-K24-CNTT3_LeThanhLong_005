package com.example.test.repository;

import com.example.test.entity.Car;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CarRepository extends JpaRepository<Car, Long> {

    Page<Car> findByIsDeletedFalse(Pageable pageable);

    Page<Car> findByModelContainingIgnoreCaseAndIsDeletedFalse(String model, Pageable pageable);

    Page<Car> findByBrandContainingIgnoreCaseAndIsDeletedFalse(String brand, Pageable pageable);

    Page<Car> findByModelContainingIgnoreCaseOrBrandContainingIgnoreCaseAndIsDeletedFalse(
            String model,
            String brand,
            Pageable pageable
    );
}
