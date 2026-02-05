class Restuarant{
public static void main(String[] args){

   String name = "Udapi Restuarant";
   String owner = "Vijayalaxmi";
   String address = "shirke";
   String branches[] = {"hoysala","Kengeri","church"};
   String managers[] = {"paddu","rangu","laxmi"};
   
   System.out.println("The Restuarant info is:");
   System.out.println("The Name of The Restuarant is: "+ name);
   System.out.println("The owner name is "+ owner);
   System.out.println("	The Restuarant address is "+address);
   System.out.println("The No of Restuarant branches:"+branches.length);
   System.out.println("The list of branches available are:");
   for(String branch:branches){
   System.out.println(branch);
   }
   }
   }
   