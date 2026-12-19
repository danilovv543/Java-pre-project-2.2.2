package web.model;

public class Car {
    private String model;
    private int topSpeed;
    private int series;

    @Override
    public String toString() {
        return "Car{" +
                "model='" + model + '\'' +
                ", topSpeed=" + topSpeed +
                ", series=" + series +
                '}';
    }

    public Car(String model, int topSpeed, int series) {
        this.model = model;
        this.topSpeed = topSpeed;
        this.series = series;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public int getTopSpeed() {
        return topSpeed;
    }

    public void setTopSpeed(int topSpeed) {
        this.topSpeed = topSpeed;
    }

    public int getSeries() {
        return series;
    }

    public void setSeries(int series) {
        this.series = series;
    }
}
