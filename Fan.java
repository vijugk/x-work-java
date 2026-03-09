class Fan {

    // ref
    static boolean isConnected;
    int currentSpeed = 0;
    static int maxSpeed = 5;

    static boolean onOrOff() {

        if (isConnected == false) {
            isConnected = true;
            System.out.println("The Fan is turned On...");
        } else {
            isConnected = false;
            System.out.println("The Fan is turned Off...");
        }

        return isConnected;
    }

    public void increaseSpeed() {

        System.out.println("increaseSpeed is invoked....");

        if (isConnected == true) {

            if (currentSpeed < maxSpeed) {
                currentSpeed++;
                System.out.println("The Current Speed is " + currentSpeed);
            } else {
                System.out.println("Max Speed Reached....");
            }

        } else {
            System.out.println("Gubee... On madu");
        }
    }

    public void decreaseSpeed() {

        System.out.println("decreaseSpeed is invoked....");

        if (isConnected == true) {

            if (currentSpeed > 0) {
                currentSpeed--;
                System.out.println("The Current Speed is " + currentSpeed);
            } else {
                System.out.println("Speed already at Minimum...");
            }

        } else {
            System.out.println("Gubee... On madu");
        }
    }
}

