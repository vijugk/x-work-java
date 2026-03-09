class WashingMachine {

    static boolean isConnected;
    int currentLevel = 0;
    static int maxLevel = 5;

    static boolean onOrOff() {

        if (isConnected == false) {
            isConnected = true;
            System.out.println("The WashingMachine is turned On...");
        } else {
            isConnected = false;
            System.out.println("The WashingMachine is turned Off...");
        }

        return isConnected;
    }

    public void increaseLevel() {

        System.out.println("increaseLevel is invoked....");

        if (isConnected == true) {

            if (currentLevel < maxLevel) {
                currentLevel++;
                System.out.println("The Current Level is " + currentLevel);
            } else {
                System.out.println("Max Level Reached...");
            }

        } else {
            System.out.println("Gubee... On madu");
        }
    }

    public void decreaseLevel() {

        System.out.println("decreaseLevel is invoked....");

        if (isConnected == true) {

            if (currentLevel > 0) {
                currentLevel--;
                System.out.println("The Current Level is " + currentLevel);
            } else {
                System.out.println("Level already Minimum...");
            }

        } else {
            System.out.println("Gubee... On madu");
        }
    }
}

