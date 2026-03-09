class Fridge {

    static String brand = "LG";
    static int capacity = 260;              
    static String type = "Double Door";
    static int energyRating = 4;             
    static boolean frostFree = true;
    static String coolingTechnology = "Smart Inverter Compressor";
    static String color = "Silver";
    static int shelves = 3;
    static boolean hasWaterDispenser = false;
    static int warrantyYears = 10;           

    public static void main(String[] args) {

        System.out.println("Brand: " + brand);
        System.out.println("Capacity: " + capacity + " Liters");
        System.out.println("Type: " + type);
        System.out.println("Energy Rating: " + energyRating + " Star");
        System.out.println("Frost Free: " + frostFree);
        System.out.println("Cooling Technology: " + coolingTechnology);
        System.out.println("Color: " + color);
        System.out.println("Number of Shelves: " + shelves);
        System.out.println("Water Dispenser: " + hasWaterDispenser);
        System.out.println("Warranty: " + warrantyYears + " Years");
    }
}
