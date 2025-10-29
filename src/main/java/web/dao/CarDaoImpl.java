package web.dao;

import org.springframework.stereotype.Repository;
import web.model.Car;

import java.time.LocalDate;
import java.util.List;

@Repository
public class CarDaoImpl implements CarDao {
    private final List<Car> cars = List.of(
            new Car("Toyota", 4, LocalDate.of(2021, 2, 15)),
            new Car("Honda", 2, LocalDate.of(2022, 3, 20)),
            new Car("BMW", 6, LocalDate.of(2020, 1, 10)),
            new Car("Mercedes", 3, LocalDate.of(2023, 4, 25)),
            new Car("Mitsubishi", 5, LocalDate.of(2024, 5, 30))
    );

    @Override
    public List<Car> getAllCars() {
        return cars;
    }
}
