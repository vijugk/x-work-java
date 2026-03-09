class SmartWatch {

    static String getBrandColor() {
        System.out.println("Fetching Brand Color...");
        return "Jet Black";
    }

    static String getClosure() {
        System.out.println("Fetching Closure Type...");
        return "Buckle";
    }

    static String getSensors() {
        System.out.println("Fetching Sensors...");
        return "Heart Rate, SpO2";
    }

    static String getCompatibleDevices() {
        System.out.println("Fetching Compatible Devices...");
        return "Android & iOS";
    }

    static boolean getVoiceCalling() {
        System.out.println("Checking Voice Calling...");
        return true;
    }

    static boolean getBluetooth() {
        System.out.println("Checking Bluetooth...");
        return true;
    }

    static int getChargeTime() {
        System.out.println("Fetching Charge Time...");
        return 2;
    }

    static int getBatteryLife() {
        System.out.println("Fetching Battery Life...");
        return 7; 
    }

    static double getOperatingRange() {
        System.out.println("Fetching Operating Range...");
        return 10.0; 
    }
}
