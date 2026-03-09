class WashingMachineExecutor {

    public static void main(String[] args) {

        WashingMachine ref = new WashingMachine();

        boolean status = WashingMachine.onOrOff();
        System.out.println("WashingMachine Connected: " + status);

        ref.increaseLevel();
        ref.increaseLevel();

        ref.decreaseLevel();

        WashingMachine.onOrOff();
    }
}
