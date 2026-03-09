class HairDrier {

    static String brand = "Philips";
    static int power = 1200;               
    static String color = "Black";
    static int heatSettings = 3;
    static int speedSettings = 2;
    static boolean coolShot = true;
    static boolean ionicTechnology = true;
    static String nozzleType = "Concentrator";
    static boolean foldable = true;
    static int warrantyYears = 2;

    public static void main(String[] args) {

        System.out.println("Brand: " + brand);
        System.out.println("Power: " + power + " Watts");
        System.out.println("Color: " + color);
        System.out.println("Heat Settings: " + heatSettings);
        System.out.println("Speed Settings: " + speedSettings);
        System.out.println("Cool Shot Feature: " + coolShot);
        System.out.println("Ionic Technology: " + ionicTechnology);
        System.out.println("Nozzle Type: " + nozzleType);
        System.out.println("Foldable: " + foldable);
        System.out.println("Warranty: " + warrantyYears + " Years");
    }
}
