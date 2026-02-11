class Bluetooth {
    static boolean isConnected;
    static boolean onoroff(){
        if(isConnected == true){
            isConnected = true;
            System.out.println("Bluetooth ON");
        } else if(isConnected ==true) {
            isConnected = false;
            System.out.println("Bluetooth OFF");
        }
        return isConnected;
    }
}
