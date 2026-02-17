class ZomatoExecutor {

    public static void main(String[] args) {

        String foodName = "Pizza";

        double  price = Zomato.search(foodName);

        System.out.println("Price of " + foodName + " is: " + price);
    }
}
