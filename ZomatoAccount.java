class ZomatoAccount{
 public static void main(String[] args){
  createAccount("Vijaya","vijaya@gmail.com","Bangalore",560076);
 }

 static void createAccount(String name,String email,String city,int pincode){
  System.out.println("Zomato name:"+name);
  System.out.println("Zomato email:"+email);
  System.out.println("Zomato city:"+city);
  System.out.println("Zomato pincode:"+pincode);
 }
}
