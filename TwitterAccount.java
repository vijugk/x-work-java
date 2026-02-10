class TwitterAccount{
 public static void main(String[] args){
  createAccount("Vijaya","9876543210","tw@123","India");
 }

 static void createAccount(String name,String phone,String password,String country){
  System.out.println("Twitter name:"+name);
  System.out.println("Twitter phone:"+phone);
  System.out.println("Twitter password:"+password);
  System.out.println("Twitter country:"+country);
 }
}