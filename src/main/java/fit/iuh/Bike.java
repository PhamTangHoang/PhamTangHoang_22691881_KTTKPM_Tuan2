package fit.iuh;

public class Bike extends Verhical {

    public Bike(String name, int price, String color) {
        super(name, price, color);
    }



    @Override
    public void getCharacteristic() {
        System.out.println("Bike characteristics:");
        System.out.println("Name: " + name);
        System.out.println("Price: " + price);
        System.out.println("Color: " + color);
    }

}
