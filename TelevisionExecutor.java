class TelevisionExecutor {

    public static void main(String[] args) {

        Television ref = new Television();

        boolean status = Television.onOrOff();
        System.out.println("Television Connected: " + status);

        ref.increaseVolume();
        ref.increaseVolume();

        ref.decreaseVolume();

        Television.onOrOff();
    }
}
