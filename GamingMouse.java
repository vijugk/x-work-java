class GamingMouse {

    static String getBrand() {
        System.out.println("Fetching Brand...");
        return "Logitech G102";
    }

    static int getDPI() {
        System.out.println("Fetching DPI...");
        return 8000;
    }

    static boolean getRGB() {
        System.out.println("Checking RGB...");
        return true;
    }

    static boolean getWired() {
        System.out.println("Checking Wired...");
        return true;
    }

    static int getButtons() {
        System.out.println("Fetching Buttons...");
        return 6;
    }
}
