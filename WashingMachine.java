class WashingMachine {
    static boolean isConnected;
    static boolean onoroff(){
        if(isConnected == false){
            isConnected = true;
            System.out.println("Washing Machine ON");
        } else if(isConnected == true){
            isConnected = false;
            System.out.println("Washing Machine OFF");
        }
        return isConnected;
    }
}
