class SwiggyAccount{
 public static void main(String[] args){
  createAccount("Vijaya","9876543210","BTM","sw@123");
 }

 static void createAccount(String name,String phone,String location,String password){
  System.out.println("Swiggy name:"+name);
  System.out.println("Swiggy phone:"+phone);
  System.out.println("Swiggy location:"+location);
  System.out.println("Swiggy password:"+password);
 }
}