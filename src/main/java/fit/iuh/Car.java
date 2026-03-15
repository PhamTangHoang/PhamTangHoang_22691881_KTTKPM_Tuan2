package fit.iuh;

public class Car extends Verhical {

    public Car(String name, int price, String color) {
        super(name, price, color);
    }



    @Override
    public void getCharacteristic() {
        System.out.println("Car characteristics:");
        System.out.println("Name: " + name);
        System.out.println("Price: " + price);
        System.out.println("Color: " + color);
    }

}