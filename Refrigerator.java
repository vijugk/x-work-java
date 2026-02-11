class Refrigerator {
    static boolean isConnected;
    static boolean onoroff(){
        if(isConnected == false){
            isConnected = true;
            System.out.println("Refrigerator ON");
        } else if(isConnected == true){
            isConnected = false;
            System.out.println("Refrigerator OFF");
        }
        return isConnected;
    }
}
