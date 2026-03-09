class GamingHeadphone {
    public static void main(String[] args) {
        String brand = "HyperX";
        String model = "Cloud Stinger";
        String connectivity = "Wired";
        String soundType = "7.1 Surround Sound";
        boolean noiseCancellation = true;
        boolean microphone = true;
        String micType = "Detachable";
        String lighting = "RGB";
        int impedance = 32;        
        int warrantyYears = 2;

        System.out.println("Brand: " + brand);
        System.out.println("Model: " + model);
        System.out.println("Connectivity: " + connectivity);
        System.out.println("Sound Type: " + soundType);
        System.out.println("Noise Cancellation: " + noiseCancellation);
        System.out.println("Microphone Available: " + microphone);
        System.out.println("Microphone Type: " + micType);
        System.out.println("Lighting: " + lighting);
        System.out.println("Impedance: " + impedance + " Ohms");
        System.out.println("Warranty: " + warrantyYears + " Years");
    }
}
