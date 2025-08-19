package app;


public class Client {

    public void run() {
        // створюємо фабрики
        TransportFactory carFactory = new CarFactory();
        TransportFactory planeFactory = new PlaneFactory();

        // створюємо об'єкти через фабрики
        Transport car = carFactory.createTransport();
        Transport plane = planeFactory.createTransport();

        // перевірка правильності створення (простий асерт через ім'я)
        assert "Car".equals(car.name()) : "Очікувався Car від CarFactory";
        assert "Plane".equals(plane.name()) : "Очікувався Plane від PlaneFactory";

        // викликаємо поведінку
        car.move();
        plane.move();
    }
}