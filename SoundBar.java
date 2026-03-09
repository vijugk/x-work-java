class SoundBar {

    static String getBrand() {
        System.out.println("Fetching Brand...");
        return "boAt Aavante Bar 1250";
    }

    static boolean getBluetooth() {
        System.out.println("Checking Bluetooth...");
        return true;
    }

    static int getPowerOutput() {
        System.out.println("Fetching Power Output...");
        return 120; // watts
    }

    static boolean getRemoteControl() {
        System.out.println("Checking Remote Control...");
        return true;
    }

    static boolean getSubwoofer() {
        System.out.println("Checking Subwoofer...");
        return true;
    }
}
