class Mixer {

    // ref
    static boolean isConnected;
    int currentSpeed = 0;
    static int maxSpeed = 8;

    // on/off method
    static boolean onOrOff() {

        if (isConnected == false) {
            isConnected = true;
            System.out.println("The Mixer is turned On...");
        } else {
            isConnected = false;
            System.out.println("The Mixer is turned Off...");
        }

        return isConnected;
    }

    // increase speed
    public void increaseSpeed() {

        System.out.println("increaseSpeed is invoked....");

        if (isConnected == true) {

            if (currentSpeed < maxSpeed) {
                currentSpeed = currentSpeed + 1;
                System.out.println("The Current Speed is " + currentSpeed);
            } else {
                System.out.println("Max Speed Reached....");
            }

        } else {
            System.out.println("Gubee... On madu");
        }
    }

    // decrease speed
    public void decreaseSpeed() {

        System.out.println("decreaseSpeed is invoked....");

        if (isConnected == true) {

            if (currentSpeed > 0) {
                currentSpeed = currentSpeed - 1;
                System.out.println("The Current Speed is " + currentSpeed);
            } else {
                System.out.println("Speed is already at Minimum...");
            }

        } else {
            System.out.println("Gubee... On madu");
        }
    }
}
