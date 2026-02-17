class DominosExecutor {

    public static void main(String[] args) {

        String foodName = "Chicken Tikka";

        int price = Dominos.search(foodName);

        if (price != 0) {
            System.out.println("The price of " + foodName + " is " + price);
        } else {
            System.out.println("Food item not found");
        }
    }
}
