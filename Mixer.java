class Mixer {

    // ref
    static boolean isConnected;
    static int currentVolume = 0;
    static int maxVolume = 8;

    // functionality
    static boolean onoroff() {

        if (isConnected == false) {
            isConnected = true;
            System.out.println("The Mixer is turned on....");
        } else {
            isConnected = false;
            System.out.println("The Mixer is turned off...");
        }

        return isConnected;
    }

    public static void increaseVolume() {

        if (isConnected == true) {

            System.out.println("Proceed to increase volume");

            if (currentVolume < maxVolume) {
                currentVolume = currentVolume + 1;
                System.out.println("The Current Volume is " + currentVolume);
            } else {
                System.out.println("Max Volume Reached....");
            }

        } else {
            System.out.println("Gube...Mixer on madu../.");
        }
    }
}
