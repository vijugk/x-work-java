class AmazonPrime {
    public static void main(String[] args) {

        String kannadaMovies[] = {"Kantara","Charlie 777","Shakahari","Blink"};
        String hindiMovies[] = {"Dhoom 3","Bell Bottom","Naam Shabana","Bahadur"};
        String teluguMovies[] = {"Patang","Cheekatilo","Premalo","V"};
        String tamilMovies[] = {"Vaa Vaathiyaar","Retta Thala","Kumki 2","Kuberaa"};
        String malayalamMovies[] = {"Ullozhukku","Bhramam","C U Soon","Ottu"};

        String kantara = kannadaMovies[0];
        String charlie777 = kannadaMovies[1];
        String shakahari = kannadaMovies[2];
        String blink = kannadaMovies[3];

        String dhoom3 = hindiMovies[0];
        String bellbottom = hindiMovies[1];
        String naamshabana = hindiMovies[2];
        String bahadur = hindiMovies[3];

        String patang = teluguMovies[0];
        String cheekatilo = teluguMovies[1];
        String premalo = teluguMovies[2];
        String v = teluguMovies[3];

        String vaavaathiyaar = tamilMovies[0];
        String rettathala = tamilMovies[1];
        String kumki2 = tamilMovies[2];
        String kuberaa = tamilMovies[3];

        String ullozhukku = malayalamMovies[0];
        String bhramam = malayalamMovies[1];
        String cusoon = malayalamMovies[2];
        String ottu = malayalamMovies[3];

        int kannadaSize = kannadaMovies.length;
        int hindiSize = hindiMovies.length;
        int teluguSize = teluguMovies.length;
        int tamilSize = tamilMovies.length;
        int malayalamSize = malayalamMovies.length;

        System.out.println("The No Movies in KannadaMovies available are: " + kannadaSize);
        System.out.println("The No Movies in hindiMovies available are: " + hindiSize);
        System.out.println("The No Movies in teluguMovies available are: " + teluguSize);
        System.out.println("The No Movies in tamilMovies available are: " + tamilSize);
        System.out.println("The No Movies in malayalamMovies available are: " + malayalamSize);

        System.out.println("The list of all languages movies available:");
        System.out.println(kantara+" "+charlie777+" "+shakahari+" "+blink);
        System.out.println(dhoom3+" "+bellbottom+" "+naamshabana+" "+bahadur);
        System.out.println(patang+" "+cheekatilo+" "+premalo+" "+v);
        System.out.println(vaavaathiyaar+" "+rettathala+" "+kumki2+" "+kuberaa);
        System.out.println(ullozhukku+" "+bhramam+" "+cusoon+" "+ottu);
    }
}
