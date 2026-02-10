class SpotifyAccount{
 public static void main(String[] args){
  createAccount("vijaya_music","vijaya@gmail.com",21,"India");
 }

 static void createAccount(String username,String email,int age,String country){
  System.out.println("Spotify username:"+username);
  System.out.println("Spotify email:"+email);
  System.out.println("Spotify age:"+age);
  System.out.println("Spotify country:"+country);
 }
}