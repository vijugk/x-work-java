class SuperMarketShop {
    public static void main(String[] args) {

        String fruits[] = {"Apple","Banana","Orange","Mango"};
        String vegetables[] = {"Potato","Tomato","Onion","Cabbage"};
        String dairyProducts[] = {"Milk","Curd","Butter","Cheese"};
        String snacks[] = {"Chips","Kurkure","Popcorn","Namkeen"};
        String beverages[] = {"Tea","Coffee","Juice","SoftDrink"};

        String apple = fruits[0];
        String banana = fruits[1];
        String orange = fruits[2];
        String mango = fruits[3];

        String potato = vegetables[0];
        String tomato = vegetables[1];
        String onion = vegetables[2];
        String cabbage = vegetables[3];

        String milk = dairyProducts[0];
        String curd = dairyProducts[1];
        String butter = dairyProducts[2];
        String cheese = dairyProducts[3];

        String chips = snacks[0];
        String kurkure = snacks[1];
        String popcorn = snacks[2];
        String namkeen = snacks[3];

        String tea = beverages[0];
        String coffee = beverages[1];
        String juice = beverages[2];
        String softdrink = beverages[3];

        int fruitsSize = fruits.length;
        int vegetablesSize = vegetables.length;
        int dairySize = dairyProducts.length;
        int snacksSize = snacks.length;
        int beveragesSize = beverages.length;

        System.out.println("The No of Fruits available are: " + fruitsSize);
        System.out.println("The No of Vegetables available are: " + vegetablesSize);
        System.out.println("The No of DairyProducts available are: " + dairySize);
        System.out.println("The No of Snacks available are: " + snacksSize);
        System.out.println("The No of Beverages available are: " + beveragesSize);

        System.out.println("The list of SuperMarket items available:");
        System.out.println(apple+" "+banana+" "+orange+" "+mango);
        System.out.println(potato+" "+tomato+" "+onion+" "+cabbage);
        System.out.println(milk+" "+curd+" "+butter+" "+cheese);
        System.out.println(chips+" "+kurkure+" "+popcorn+" "+namkeen);
        System.out.println(tea+" "+coffee+" "+juice+" "+softdrink);
    }
}
