class AirConditioner {

    static String getBrand() {
        System.out.println("Fetching Brand...");
        return "Voltas Split AC";
    }

    static double getTonnage() {
        System.out.println("Fetching Tonnage...");
        return 1.5;
    }

    static int getStarRating() {
        System.out.println("Fetching Star Rating...");
        return 5;
    }

    static boolean getInverter() {
        System.out.println("Checking Inverter...");
        return true;
    }

    static boolean getCopperCondenser() {
        System.out.println("Checking Copper Condenser...");
        return true;
    }
}
