class AirCondtioner {
    public static void main(String[] args) {
        String brand = "Samsung";
        String type = "Split AC";
        int capacity = 2;            
        int temperature = 24;        
        boolean inverter = true;
        String color = "White";
        int starRating = 5;
        boolean wifiEnabled = true;
        String refrigerant = "R32";
        int warrantyYears = 10;      

        System.out.println("Air Conditioner Features:");
        System.out.println("Brand: " + brand);
        System.out.println("Type: " + type);
        System.out.println("Capacity: " + capacity + " Ton");
        System.out.println("Temperature Setting: " + temperature + "°C");
        System.out.println("Inverter Technology: " + inverter);
        System.out.println("Color: " + color);
        System.out.println("Star Rating: " + starRating + " Star");
        System.out.println("WiFi Enabled: " + wifiEnabled);
        System.out.println("Refrigerant Type: " + refrigerant);
        System.out.println("Warranty: " + warrantyYears + " Years");
    }
}
