class Gym {
    public static void main(String[] args) {

        String name = "PowerFit Gym";
        String owner = "Ravi";
        String location = "Kengeri";
        String branches[] = {"RR Nagar","Bidadi","Mysore Road"};
        String trainers[] = {"Arjun","Kiran","Manoj"};

        System.out.println("The Gym info is:");
        System.out.println("Gym Name: " + name);
        System.out.println("Owner Name: " + owner);
        System.out.println("Location: " + location);
        System.out.println("Number of Branches: " + branches.length);

        System.out.println("Branches available:");
        for(String branch : branches){
            System.out.println(branch);
        }
    }
}
