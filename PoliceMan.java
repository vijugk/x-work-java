class PoliceMan {
    public static void main(String[] args) {

        String name = "Raju";
        String rank = "Inspector";
        String station = "Kengeri Police Station";
        String duties[] = {"Traffic Control","Investigation","Patrolling"};
        String shifts[] = {"Morning","Afternoon","Night"};

        System.out.println("Police Info:");
        System.out.println("Name: " + name);
        System.out.println("Rank: " + rank);
        System.out.println("Station: " + station);
        System.out.println("Duties Count: " + duties.length);

        for(String duty : duties){
            System.out.println(duty);
        }
    }
}
