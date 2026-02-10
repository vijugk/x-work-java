class PaytmAccount{
 public static void main(String[] args){
  createAccount("Vijaya","9876543210","vijaya@upi",560001);
 }

 static void createAccount(String name,String mobile,String upi,int pincode){
  System.out.println("Paytm name:"+name);
  System.out.println("Paytm mobile:"+mobile);
  System.out.println("Paytm upi:"+upi);
  System.out.println("Paytm pincode:"+pincode);
 }
}