class VacuumCleaner {

    static String getBrand() {
        System.out.println("Fetching Brand...");
        return "Eureka Forbes";
    }

    static int getPower() {
        System.out.println("Fetching Power...");
        return 1400;
    }

    static boolean getBlower() {
        System.out.println("Checking Blower...");
        return true;
    }

    static boolean getHEPAFilter() {
        System.out.println("Checking HEPA Filter...");
        return true;
    }

    static double getCapacity() {
        System.out.println("Fetching Dust Capacity...");
        return 2.0;
    }
}
