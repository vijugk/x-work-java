class PostMan {
    public static void main(String[] args) {

        String name = "India Post";
        String postmanName = "Ramesh";
        String area = "Kengeri";
        String routes[] = {"Street1","Street2","Street3"};
        String parcels[] = {"Document","SpeedPost","Parcel"};

        System.out.println("PostMan Info:");
        System.out.println("Post Office Name: " + name);
        System.out.println("Postman Name: " + postmanName);
        System.out.println("Area: " + area);
        System.out.println("Number of Routes: " + routes.length);

        for(String route : routes){
            System.out.println(route);
        }
    }
}
