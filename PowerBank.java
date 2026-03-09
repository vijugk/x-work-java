class PowerBank {
    static boolean isConnected;
    static boolean onoroff(){
        if(isConnected == false){
            isConnected = true;
            System.out.println("PowerBank ON");
        } else if(isConnected == true){
            isConnected = false;
            System.out.println("PowerBank OFF");
        }
        return isConnected;
    }
}
