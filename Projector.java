class Projector {

    static String getBrand() {
        System.out.println("Fetching Brand...");
        return "Egate i9";
    }

    static String getResolution() {
        System.out.println("Fetching Resolution...");
        return "1080p";
    }

    static boolean getHDMI() {
        System.out.println("Checking HDMI...");
        return true;
    }

    static boolean getWiFi() {
        System.out.println("Checking WiFi...");
        return true;
    }

    static int getBrightness() {
        System.out.println("Fetching Brightness...");
        return 3600;
    }
}
