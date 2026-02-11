class Mobile {

    static boolean isConnected;

    static boolean onoroff() {

        if(isConnected == false) {
            isConnected = true;
            System.out.println("The Mobile is turned ON...");
        } 
        else if(isConnected == true) {
            isConnected = false;
            System.out.println("The Mobile is turned OFF...");
        }

        return isConnected;
    }
}

