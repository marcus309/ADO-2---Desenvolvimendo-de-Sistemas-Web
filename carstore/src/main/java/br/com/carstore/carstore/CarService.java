package br.com.carstore.carstore;

import java.util.List;

public interface CarService {
    Car save(Car car);
    List<Car> findAll();
    void update(Long id, Car car);
    void deleteById(Long id);
}