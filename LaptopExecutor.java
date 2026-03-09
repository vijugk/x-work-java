class LaptopExecutor {

    public static void main(String[] args) {

        Laptop ref = new Laptop();

        boolean status = Laptop.onOrOff();
        System.out.println("Laptop Connected: " + status);

        ref.increaseBrightness();
        ref.increaseBrightness();

        ref.decreaseBrightness();

        Laptop.onOrOff();
    }
}
