package com.example.test.service;


import com.example.test.dto.CarRequest;
import com.example.test.dto.CarResponse;
import com.example.test.entity.Car;
import com.example.test.entity.CarStatus;
import com.example.test.exception.CarNotFoundException;
import com.example.test.repository.CarRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CarService {

    private final CarRepository carRepository;

    public Page<CarResponse> getAllCars(String keyword, int page, int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("id").descending());

        Page<Car> cars;

        if (keyword == null || keyword.isBlank()) {
            cars = carRepository.findByIsDeletedFalse(pageable);
        } else {
            cars = carRepository.findByModelContainingIgnoreCaseOrBrandContainingIgnoreCaseAndIsDeletedFalse(
                    keyword,
                    keyword,
                    pageable
            );
        }

        return cars.map(this::toResponse);
    }

    public CarResponse createCar(CarRequest request) {
        Car car = Car.builder()
                .model(request.getModel())
                .brand(request.getBrand())
                .price(request.getPrice())
                .status(request.getStatus() == null ? CarStatus.AVAILABLE : request.getStatus())
                .isDeleted(false)
                .build();

        return toResponse(carRepository.save(car));
    }

    public CarResponse updateCar(Long id, CarRequest request) {
        Car car = findCarById(id);

        car.setModel(request.getModel());
        car.setBrand(request.getBrand());
        car.setPrice(request.getPrice());
        car.setStatus(request.getStatus() == null ? CarStatus.AVAILABLE : request.getStatus());

        return toResponse(carRepository.save(car));
    }

    public CarResponse patchCar(Long id, CarRequest request) {
        Car car = findCarById(id);

        if (request.getModel() != null && !request.getModel().isBlank()) {
            car.setModel(request.getModel());
        }

        if (request.getBrand() != null && !request.getBrand().isBlank()) {
            car.setBrand(request.getBrand());
        }

        if (request.getPrice() != null && request.getPrice() > 0) {
            car.setPrice(request.getPrice());
        }

        if (request.getStatus() != null) {
            car.setStatus(request.getStatus());
        }

        return toResponse(carRepository.save(car));
    }

    public void deleteCar(Long id) {
        Car car = findCarById(id);

        car.setIsDeleted(true);
        carRepository.save(car);
    }

    private Car findCarById(Long id) {
        Car car = carRepository.findById(id)
                .orElseThrow(() -> new CarNotFoundException(id));

        if (Boolean.TRUE.equals(car.getIsDeleted())) {
            throw new CarNotFoundException(id);
        }

        return car;
    }

    private CarResponse toResponse(Car car) {
        return CarResponse.builder()
                .id(car.getId())
                .model(car.getModel())
                .brand(car.getBrand())
                .price(car.getPrice())
                .status(car.getStatus())
                .build();
    }
}