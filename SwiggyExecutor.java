class SwiggyExecutor {

    public static void main(String[] args) {

        String foodName1 = "Set Dosa";
        int price1 = Swiggy.search(foodName);
        System.out.println("Food Item: " + foodName + "  is: " + price);

        String foodName2 = "Chicken Burger";
        int price2 = Swiggy.search(foodName);
        System.out.println("Food Item: " + foodName + "  is: " + price);

        String foodName3 = "Mutton Biryani";
        int price3 = Swiggy.search(foodName);
        System.out.println("Food Item: " + foodName + "  is: " + price);

        String foodName4 = "Filter Coffee";
        int price4 = Swiggy.search(foodName);
        System.out.println("Food Item: " + foodName+ "  is: " + price);

        String foodName5 = "Brownie";
        int price5 = Swiggy.search(foodName);
        System.out.println("Food Item: " + foodName + " is: " + price);

    }
}
