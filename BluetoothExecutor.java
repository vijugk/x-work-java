class BluetoothExecutor {

    public static void main(String[] args) {

        boolean ref = Bluetooth.onoroff();
        System.out.println("The Bluetooth is Connected " + ref);

    }
}