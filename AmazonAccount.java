class AmazonAccount{
 public static void main(String[] args){
  createAccount("Vijaya","9876543210","am@123","Bangalore");
 }

 static void createAccount(String name,String mobile,String password,String city){
  System.out.println("Amazon name:"+name);
  System.out.println("Amazon mobile:"+mobile);
  System.out.println("Amazon password:"+password);
  System.out.println("Amazon city:"+city);
 }
}