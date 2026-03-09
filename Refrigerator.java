class Refrigerator {

    static boolean isConnected;
    int currentTemperature = 5;
    static int maxTemperature = 10;

    static boolean onOrOff() {

        if (isConnected == false) {
            isConnected = true;
            System.out.println("The Refrigerator is turned On...");
        } else {
            isConnected = false;
            System.out.println("The Refrigerator is turned Off...");
        }

        return isConnected;
    }

    public void increaseTemperature() {

        System.out.println("increaseTemperature is invoked....");

        if (isConnected == true) {

            if (currentTemperature < maxTemperature) {
                currentTemperature++;
                System.out.println("The Current Temperature is " + currentTemperature);
            } else {
                System.out.println("Max Temperature Reached...");
            }

        } else {
            System.out.println("Gubee... On madu");
        }
    }

    public void decreaseTemperature() {

        System.out.println("decreaseTemperature is invoked....");

        if (isConnected == true) {

            if (currentTemperature > 0) {
                currentTemperature--;
                System.out.println("The Current Temperature is " + currentTemperature);
            } else {
                System.out.println("Temperature already Minimum...");
            }

        } else {
            System.out.println("Gubee... On madu");
        }
    }
}
