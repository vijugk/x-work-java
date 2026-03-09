class Laptop{
    static String getProcessor(){
		System.out.println("Fetching Processor...");
		return "Intel i5";}
    static int getRAM(){System.out.println("Fetching RAM...");
	return 16;}
    static int getStorage(){
		System.out.println("Fetching Storage...");
		return 512;}
    static double getScreenSize(){
		System.out.println("Fetching Screen...");
		return 15.6;}
    static boolean getBluetooth(){
		System.out.println("Checking Bluetooth...");
		return true;}
    static int getBatteryBackup(){
		System.out.println("Fetching Battery...");
		return 8;}
}
