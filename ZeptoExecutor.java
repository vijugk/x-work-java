class ZeptoExecutor {

    public static void main(String[] args) {

        String productName = "Milk";
        double price = Zepto.getProductPrice(productName);

        System.out.println("The price of " + productName + " in Zepto is: " + price);

    }
}
