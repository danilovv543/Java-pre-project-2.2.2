package web.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import web.model.Car;

import java.util.ArrayList;
import java.util.List;

@Service
public class CarServiceImpl implements CarService {

    private List<Car> carList;


    public CarServiceImpl() {
        carList = new ArrayList<>();
        carList.add(new Car("BMW", 240, 2025));
        carList.add(new Car("BMW", 280, 2025));
        carList.add(new Car("Mercedes Benz", 250, 2007));
        carList.add(new Car("Ford", 180, 2016));
        carList.add(new Car("Mazda", 210, 2020));
    }

    @Override
    public List<Car> getCountOfCars(int count) {
        int truCount;
        if(count > carList.size() || count < 1) {
            truCount = carList.size();
        } else {
            truCount = count;
        }

        return List.copyOf(carList.stream().limit(truCount).toList());
    }

}
