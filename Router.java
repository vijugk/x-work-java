class Router {

    static String getBrand() {
        System.out.println("Fetching Brand...");
        return "TP-Link Archer C6";
    }

    static boolean getDualBand() {
        System.out.println("Checking Dual Band...");
        return true;
    }

    static int getAntennas() {
        System.out.println("Fetching Antennas...");
        return 4;
    }

    static int getSpeed() {
        System.out.println("Fetching Speed...");
        return 1200;
    }

    static boolean getMU_MIMO() {
        System.out.println("Checking MU-MIMO...");
        return true;
    }
}
