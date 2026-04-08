package br.com.carstore.carstore;

import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;

@Service
public class CarServiceImpl implements CarService {

    private List<Car> cars = new ArrayList<>();
    private Long nextId = 1L;

    @Override
    public Car save(Car car) {
        car.setId(nextId++);
        cars.add(car);
        return car;
    }

    @Override
    public List<Car> findAll() {
        return cars;
    }

    @Override
    public void update(Long id, Car updatedCar) {
        for (int i = 0; i < cars.size(); i++) {
            if (cars.get(i).getId().equals(id)) {
                updatedCar.setId(id);
                cars.set(i, updatedCar);
                return;
            }
        }
    }

    @Override
    public void deleteById(Long id) {
        cars.removeIf(car -> car.getId().equals(id));
    }
}