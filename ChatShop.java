class ChatShop{
public static void main(String[] Chats){
String chatNames[] = {"papdi chat","Dahi puri",};
String papdichat = chatNames[0];
String Dahipuri = chatNames[1];
int size = chatNames.length;
System.out.println("The No of chats available are:"+size);
System.out.println("The List of chats available:");
System.out.println(papdichat+" "+Dahipuri);
System.out,println("The list of chat names using for each");
 for(String chatName:chatNames){
	 
	 System.out.println(chatName);
}
}
}
