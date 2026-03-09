class Monitor {

    static String getBrand() {
        System.out.println("Fetching Brand...");
        return "LG 22MP68VQ";
    }

    static double getScreenSize() {
        System.out.println("Fetching Screen Size...");
        return 21.5;
    }

    static String getResolution() {
        System.out.println("Fetching Resolution...");
        return "Full HD";
    }

    static boolean getHDMI() {
        System.out.println("Checking HDMI...");
        return true;
    }

    static int getRefreshRate() {
        System.out.println("Fetching Refresh Rate...");
        return 75;
    }
}
