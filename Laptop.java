class Laptop {
    static boolean isConnected;
    static boolean onoroff(){
        if(isConnected == true){
            isConnected = false;
            System.out.println("Laptop ON");
        } else if(isConnected == false) {
            isConnected = true;
            System.out.println("Laptop OFF");
        }
        return isConnected;
    }
}