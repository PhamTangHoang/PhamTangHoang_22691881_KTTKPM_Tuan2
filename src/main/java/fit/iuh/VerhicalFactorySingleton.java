package fit.iuh;

public class VerhicalFactorySingleton {
    private static  VerhicalFactorySingleton instance;

    private VerhicalFactorySingleton() {
    }

    public static VerhicalFactorySingleton getInstance() {
        if (instance == null) {
            instance = new VerhicalFactorySingleton();
        }
        return instance;
    }

    public Verhical createVerhical(String type, String name, int price, String color) {
        switch (type.toLowerCase()) {
            case "car":
                return new Car(name, price, color);
            case "bike":
                return new Bike(name, price, color);
            case "truck":
                return new Truck(name, price, color);
            default:
                throw new IllegalArgumentException("Unknown verhical type: " + type);
        }
    }
}
