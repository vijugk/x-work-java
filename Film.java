class Film {
    public static void main(String[] args) {

        String filmName = "Kantara";
        String director = "Rishab Shetty";
        String language = "Kannada";
        String actors[] = {"Rishab","Sapthami","Kishore"};
        String songs[] = {"Varaha Roopam","Karma Song","Singara Siriye"};

        System.out.println("Film Info:");
        System.out.println("Film Name: " + filmName);
        System.out.println("Director: " + director);
        System.out.println("Language: " + language);
        System.out.println("Actors Count: " + actors.length);

        for(String actor : actors){
            System.out.println(actor);
        }
    }
}
