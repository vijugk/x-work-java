class OlaAccount{
 public static void main(String[] args){
  createAccount("Vijaya","9876543210","Bike","India");
 }

 static void createAccount(String name,String phone,String vehicle,String country){
  System.out.println("Ola name:"+name);
  System.out.println("Ola phone:"+phone);
  System.out.println("Ola vehicle:"+vehicle);
  System.out.println("Ola country:"+country);
 }
}