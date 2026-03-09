class MixerExecutor {

    public static void main(String[] args) {

        Mixer ref = new Mixer();

        // turn ON
        boolean status = Mixer.onOrOff();
        System.out.println("Mixer Connected: " + status);

        // increase speed
        ref.increaseSpeed();
        ref.increaseSpeed();
        ref.increaseSpeed();

        // decrease speed
        ref.decreaseSpeed();
        ref.decreaseSpeed();

        // turn OFF
        Mixer.onOrOff();
    }
}
