class WaterPurifier {

    static String getBrand() {
        System.out.println("Fetching Brand...");
        return "Kent RO";
    }

    static boolean getRO() {
        System.out.println("Checking RO...");
        return true;
    }

    static boolean getUV() {
        System.out.println("Checking UV...");
        return true;
    }

    static int getCapacity() {
        System.out.println("Fetching Capacity...");
        return 8;
    }

    static boolean getTDSControl() {
        System.out.println("Checking TDS Control...");
        return true;
    }
}
