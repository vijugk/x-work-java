class AirFryer {

    static String getBrand() {
        System.out.println("Fetching Brand...");
        return "Pigeon Healthifry";
    }

    static int getCapacity() {
        System.out.println("Fetching Capacity...");
        return 4; // liters
    }

    static int getPower() {
        System.out.println("Fetching Power...");
        return 1200;
    }

    static boolean getTemperatureControl() {
        System.out.println("Checking Temperature Control...");
        return true;
    }

    static boolean getAutoShutOff() {
        System.out.println("Checking Auto Shut Off...");
        return true;
    }
}
