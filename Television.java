class Television {
    static boolean isConnected;
    static boolean onoroff(){
        if(isConnected == false){
            isConnected = true;
            System.out.println("TV ON");
        } else if(isConnected == true) {
            isConnected = false;
            System.out.println("TV OFF");
        }
        return isConnected;
    }
}
