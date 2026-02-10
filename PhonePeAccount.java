class PhonePeAccount{
 public static void main(String[] args){
  createAccount("Vijaya","9876543210","SBI","pp@123");
 }

 static void createAccount(String name,String mobile,String bank,String password){
  System.out.println("PhonePe name:"+name);
  System.out.println("PhonePe mobile:"+mobile);
  System.out.println("PhonePe bank:"+bank);
  System.out.println("PhonePe password:"+password);
 }
}