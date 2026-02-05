class ECommerce {
    public static void main(String[] args) {

        String company = "Flipkart";
        String founder = "Sachin Bansal";
        String location = "Bangalore";
        String categories[] = {"Electronics","Fashion","Grocery"};
        String deliveryPartners[] = {"Ekart","Delhivery","BlueDart"};

        System.out.println("E-Commerce Info:");
        System.out.println("Company Name: " + company);
        System.out.println("Founder: " + founder);
        System.out.println("Location: " + location);
        System.out.println("Categories Count: " + categories.length);

        for(String category : categories){
            System.out.println(category);
        }
    }
}
