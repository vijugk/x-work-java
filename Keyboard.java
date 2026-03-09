class Keyboard {

    static String getBrand() {
        System.out.println("Fetching Brand...");
        return "HP K500F";
    }

    static boolean getBacklit() {
        System.out.println("Checking Backlit...");
        return true;
    }

    static boolean getMechanical() {
        System.out.println("Checking Mechanical...");
        return false;
    }

    static boolean getWired() {
        System.out.println("Checking Wired...");
        return true;
    }

    static int getKeys() {
        System.out.println("Fetching Keys...");
        return 104;
    }
}
