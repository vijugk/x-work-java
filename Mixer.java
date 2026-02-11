class Mixer{
//ref
static boolean isConnected ;
static boolean onoroff(){
if (isConnected ==false){
isConnected = true;
System.out.println("The Mixer is turned on....");
}
else if(isConnected ==true){
isConnected = false;
System.out.println("The Mixer is turned off...");
}
return isConnected;
}
}


 