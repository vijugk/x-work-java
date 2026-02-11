class Fan {
    static boolean isConnected;
    static boolean onoroff(){
        if(isConnected == false){
            isConnected = true;
            System.out.println("Fan is ON");
		}
       else if(isConnected == true)
{          isConnected = false;
            System.out.println("Fan is OFF");
        }
        return isConnected;
    }
}
