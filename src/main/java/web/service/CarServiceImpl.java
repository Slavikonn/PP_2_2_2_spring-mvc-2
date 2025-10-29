package web.service;

import org.springframework.stereotype.Service;
import web.dao.CarDao;
import web.model.Car;

import java.util.List;

@Service
public class CarServiceImpl implements CarService {
    private final CarDao carDao;

    public CarServiceImpl(CarDao carDao) {
        this.carDao = carDao;
    }

    @Override
    public List<Car> getCarsByCount(Integer count) {
        List<Car> allCars = carDao.getAllCars();

        if (count == 0) {
            return List.of();
        }
        if (count < 0 || count > 5) {
            return allCars;
        }
        return allCars.subList(0, count);
    }
}
