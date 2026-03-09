class Laptop {

    static boolean isConnected;
    int currentBrightness = 0;
    static int maxBrightness = 10;

    static boolean onOrOff() {

        if (isConnected == false) {
            isConnected = true;
            System.out.println("The Laptop is turned On...");
        } else {
            isConnected = false;
            System.out.println("The Laptop is turned Off...");
        }

        return isConnected;
    }

    public void increaseBrightness() {

        System.out.println("increaseBrightness is invoked....");

        if (isConnected == true) {

            if (currentBrightness < maxBrightness) {
                currentBrightness++;
                System.out.println("The Current Brightness is " + currentBrightness);
            } else {
                System.out.println("Max Brightness Reached...");
            }

        } else {
            System.out.println("Gubee... On madu");
        }
    }

    public void decreaseBrightness() {

        System.out.println("decreaseBrightness is invoked....");

        if (isConnected == true) {

            if (currentBrightness > 0) {
                currentBrightness--;
                System.out.println("The Current Brightness is " + currentBrightness);
            } else {
                System.out.println("Brightness already Minimum...");
            }

        } else {
            System.out.println("Gubee... On madu");
        }
    }
}
