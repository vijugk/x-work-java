class RedCrossBlood {

 public static void main(String[] args){

  createDonorAccount("vvv111@gmail.com",14754,"Vijayalaxmi",
  "G K","Vijayalaxmi G k",478894,"vv@123","vv@123");
 }

 static void createDonorAccount(String emailId,int donorId,String firstName,
 String lastName,String userName,int zipCode,String password,String repeatPassword){

   System.out.println("The donor emailId is:"+emailId);
   System.out.println("The donorId is:"+donorId);
   System.out.println("The donor userName is:"+userName);
   System.out.println("The donor firstName :"+firstName);
   System.out.println("The donor lastName :"+lastName);
   System.out.println("The donor zipCode is:"+zipCode);
   System.out.println("The donor password is:"+password);
   System.out.println("The donor repeatPassword is:"+repeatPassword);
 }
}
