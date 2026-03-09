class FanExecutor {

    public static void main(String[] args) {

        Fan ref = new Fan();

        boolean status = Fan.onOrOff();
        System.out.println("Fan Connected: " + status);

        ref.increaseSpeed();
        ref.increaseSpeed();

        ref.decreaseSpeed();

        Fan.onOrOff();
    }
}
