package fit.iuh;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        VerhicalFactorySingleton verhicalFactorySingleton = VerhicalFactorySingleton.getInstance();

        verhicalFactorySingleton.createVerhical("car", "Honda Accord", 28000, "White").getCharacteristic();
        verhicalFactorySingleton.createVerhical("bike", "Ducati Panigale", 20000, "Green").getCharacteristic();
        verhicalFactorySingleton.createVerhical("truck", "Ducati Panigale", 20000, "Red").getCharacteristic();
    }
}