class CCTV {

    static String getBrand() {
        System.out.println("Fetching Brand...");
        return "CP Plus";
    }

    static boolean getNightVision() {
        System.out.println("Checking Night Vision...");
        return true;
    }

    static boolean getMotionDetection() {
        System.out.println("Checking Motion Detection...");
        return true;
    }

    static String getResolution() {
        System.out.println("Fetching Resolution...");
        return "1080p";
    }

    static boolean getWireless() {
        System.out.println("Checking Wireless...");
        return true;
    }
}
