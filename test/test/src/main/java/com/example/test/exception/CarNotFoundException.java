package com.example.test.exception;

public class CarNotFoundException extends RuntimeException {

    public CarNotFoundException(Long id) {
        super("Không tìm thấy xe có id = " + id);
    }
}
