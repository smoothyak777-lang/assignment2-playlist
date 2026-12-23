public class Main {
    public static void main(String[] args) {
        Artist aru = new Artist("Aru Nova", "pop", 2018);
        Artist kairat = new Artist("Kairat Pulse", "rock", 2015);
        Artist invalidArtist = new Artist("   ", "", 1800);

        Song s1 = new Song("Shyngys", aru, 185);
        Song s2 = new Song("Night Road", aru, 210);
        Song s3 = new Song("Steppe Wind", kairat, 240);
        Song s4 = new Song("City Lights", kairat, 195);
        Song invalidSong = new Song("", null, 5000);

        System.out.println("=== Artists ===");
        System.out.println(aru);
        System.out.println(kairat);
        System.out.println("Invalid artist: " + invalidArtist);

        System.out.println("\n=== Invalid Song ===");
        System.out.println(invalidSong);

        Playlist study = new Playlist("Study Mix", 5);
        study.add(s1);
        study.add(s2);
        study.add(s3);

        Playlist gym = new Playlist("Gym Mix", 4);
        gym.add(s1);
        gym.add(s4);

        study.playAll();
        study.playAll();
        gym.playAll();

        s1.like();
        s1.like();
        s2.like();
        s4.like();

        System.out.println("\n=== Playlists Before Edits ===");
        study.printReport();
        System.out.println();
        gym.printReport();

        System.out.println("\n=== Shared Song Proof ===");
        System.out.println("Same object: " + (study.get(0) == gym.get(0)));
        System.out.println("Plays in Study Mix: " + study.get(0).getPlays());
        System.out.println("Plays in Gym Mix: " + gym.get(0).getPlays());

        System.out.println("\n=== moveUp, remove, mostPlayed ===");
        System.out.println("moveUp(2): " + study.moveUp(2));
        System.out.println("Removed index 1: " + study.remove(1));
        study.printReport();
        System.out.println("Most played in Study Mix: " + study.mostPlayed());

        System.out.println("\n=== Defensive Copy Proof ===");
        Song[] copy = study.getSongs();
        copy[0] = null;
        System.out.println("copy[0]: " + copy[0]);
        System.out.println("study.get(0): " + study.get(0));
    }
}