package fit.iuh;

public abstract class Verhical {
    protected String name;
    protected int price;
    protected String color;

    public Verhical(String name, int price, String color) {
        this.name = name;
        this.price = price;
        this.color = color;
    }


    public abstract void getCharacteristic();
}
