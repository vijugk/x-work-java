class Tablet {

    static String getBrand() {
        System.out.println("Fetching Brand...");
        return "Samsung Galaxy Tab A8";
    }

    static int getRAM() {
        System.out.println("Fetching RAM...");
        return 4;
    }

    static int getBattery() {
        System.out.println("Fetching Battery...");
        return 7040;
    }

    static boolean getWiFi() {
        System.out.println("Checking WiFi...");
        return true;
    }

    static double getScreenSize() {
        System.out.println("Fetching Screen Size...");
        return 10.5;
    }
}
