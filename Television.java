class Television {

    static boolean isConnected;
    int currentVolume = 0;
    static int maxVolume = 20;

    static boolean onOrOff() {

        if (isConnected == false) {
            isConnected = true;
            System.out.println("The Television is turned On...");
        } else {
            isConnected = false;
            System.out.println("The Television is turned Off...");
        }

        return isConnected;
    }

    public void increaseVolume() {

        System.out.println("increaseVolume is invoked....");

        if (isConnected == true) {

            if (currentVolume < maxVolume) {
                currentVolume++;
                System.out.println("The Current Volume is " + currentVolume);
            } else {
                System.out.println("Max Volume Reached....");
            }

        } else {
            System.out.println("Gubee... On madu");
        }
    }

    public void decreaseVolume() {

        System.out.println("decreaseVolume is invoked....");

        if (isConnected == true) {

            if (currentVolume > 0) {
                currentVolume--;
                System.out.println("The Current Volume is " + currentVolume);
            } else {
                System.out.println("Volume already at Minimum...");
            }

        } else {
            System.out.println("Gubee... On madu");
        }
    }
}

