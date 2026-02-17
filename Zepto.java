class Zepto {

    public static double getProductPrice(String productName) {

        double price = 0.0;

        if(productName.equals("Milk")) {
            price = 28.00;
            return price;
        }
        else if(productName.equals("Bread")) {
            price = 35.00;
            return price;
        }
        else if(productName.equals("Butter")) {
            price = 52.00;
            return price;
        }
        else if(productName.equals("Rice")) {
            price = 45.00;
            return price;
        }
        else if(productName.equals("Sugar")) {
            price = 38.00;
            return price;
        }
        else if(productName.equals("Eggs")) {
            price = 60.00;
            return price;
        }
        else if(productName.equals("Cheese")) {
            price = 110.00;
            return price;
        }
        else if(productName.equals("TeaPowder")) {
            price = 250.00;
            return price;
        }
        else if(productName.equals("Coffee")) {
            price = 300.00;
            return price;
        }
        else if(productName.equals("Chocolate")) {
            price = 100.00;
            return price;
        }

        return price;
    }
}
