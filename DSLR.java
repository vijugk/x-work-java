class DSLR {

    static String getBrand() {
        System.out.println("Fetching Brand...");
        return "Canon EOS 1500D";
    }

    static double getMegapixels() {
        System.out.println("Fetching Megapixels...");
        return 24.1;
    }

    static boolean getWiFi() {
        System.out.println("Checking WiFi...");
        return true;
    }

    static boolean getFlash() {
        System.out.println("Checking Flash...");
        return true;
    }

    static int getBatteryShots() {
        System.out.println("Fetching Battery Shots...");
        return 500;
    }
}
