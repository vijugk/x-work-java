class Shop{
public static void main(String[] args){
String shopName = "Pavitra";
String location = "Rajajinagar 5th block";
String workers[] = {"ramesh","suresh","mahesh","jyothi","kavya",};

System.out.println("Enter the Shop info:");
System.out.println("Enter the Shopname:+shopName");
System.out.println("The shop Location:+location");
System.out.println("Workers:+workers");
System.out.println(ramesh+" "+suresh+" "+mahesh+" "+jyothi+" "+kavya);
int size = workers.length;
for(String worker:workers) {
System .out.println(worker);
}
}
}
