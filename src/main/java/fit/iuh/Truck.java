package fit.iuh;

public class Truck extends Verhical {

    public Truck(String name, int price, String color) {
        super(name, price, color);
    }



    @Override
    public void getCharacteristic() {
        System.out.println("Truck characteristics:");
        System.out.println("Name: " + name);
        System.out.println("Price: " + price);
        System.out.println("Color: " + color);
    }

}