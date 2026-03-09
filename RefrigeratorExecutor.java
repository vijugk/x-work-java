class RefrigeratorExecutor {

    public static void main(String[] args) {

        Refrigerator ref = new Refrigerator();

        boolean status = Refrigerator.onOrOff();
        System.out.println("Refrigerator Connected: " + status);

        ref.increaseTemperature();
        ref.increaseTemperature();

        ref.decreaseTemperature();

        Refrigerator.onOrOff();
    }
}

