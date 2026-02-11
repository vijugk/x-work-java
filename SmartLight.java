class SmartLight {
    static boolean isConnected;
    static boolean onoroff(){
        if(isConnected == false){
            isConnected = true;
            System.out.println("Smart Light ON");
        } else if(isConnected == true) {
            isConnected = false;
            System.out.println("Smart Light OFF");
        }
        return isConnected;
    }
}
