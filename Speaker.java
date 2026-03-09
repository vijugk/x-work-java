class Speaker {
	//ref
	static boolean isConnected;
	int currentVolume;
	static int maxVolume=8;		
			
	static boolean onOrOff(){ //methods-onOrOff return type- boolean
		if(isConnected == false) // relational operators == . // false==false
		{
			isConnected = true; //reinitialization
			System.out.println("The Speaker is turned On...");
		}
		else if(isConnected == true){
 		isConnected = false; // true==false
		System.out.println("The Speaker is turned Off...");
	}
	return isConnected ;
	}
public void increaseVolume(){
	System.out.println("increaseVolume is invoked....");
	System.out.println("Number of arguments:" +0);
if(isConnected == true) //false == true if(0<8)
{
	if(currentVolume < maxVolume)
	{
		currentVolume = currentVolume + 1;
		System.out.println("The Current Volume is " + currentVolume );
	}
    else{
	System.out.println("Max Volume Reached....");
        }
	}
		else
		{
	System.out.println("Gubee... On madu");
	    }
}
public void decreaseVolume() {

    System.out.println("decreaseVolume is invoked....");

    if (isConnected == true) {

        if (currentVolume > 0) {
            currentVolume = currentVolume - 1;
            System.out.println("The Current Volume is " + currentVolume);
        } else {
            System.out.println("Volume is already at Minimum...");
        }

    } else {
        System.out.println("Gubee... On madu");
    }
}

}