public class LabTests {
    private static int passed = 0;
    private static int failed = 0;

    private static void check(String name, boolean condition) {
        if (condition) {
            passed++;
            System.out.println("[PASS] " + name);
        } else {
            failed++;
            System.out.println("[FAIL] " + name);
        }
    }

    public static void main(String[] args) {
        // Normal cases
        Artist aru = new Artist("Aru Nova", "pop", 2018);
        check("Artist valid fields and isActiveIn",
                aru.getName().equals("Aru Nova")
                && aru.getGenre().equals("pop")
                && aru.getDebutYear() == 2018
                && aru.isActiveIn(2020)
                && aru.toString().equals("Aru Nova (pop, since 2018)"));

        Song s1 = new Song("Shyngys", aru, 185);
        s1.play();
        s1.play();
        boolean likedFirst = s1.like();
        check("Song play like likeRate and duration",
                likedFirst
                && s1.getPlays() == 2
                && s1.getLikes() == 1
                && Math.abs(s1.likeRate() - 0.5) < 1e-9
                && s1.duration().equals("3:05"));

        Song s2 = new Song("Night Road", aru, 210);
        Playlist p = new Playlist("Mix", 5);
        check("Playlist add and totalSeconds",
                p.add(s1) && p.add(s2)
                && p.getCount() == 2
                && p.totalSeconds() == 395);

        boolean moved = p.moveUp(1);
        Song removed = p.remove(0);
        check("Playlist moveUp and remove without gaps",
                moved && removed == s2
                && p.getCount() == 1
                && p.get(0) == s1
                && p.get(1) == null);

        Playlist tie = new Playlist("Tie", 5);
        Song t1 = new Song("One", aru, 100);
        Song t2 = new Song("Two", aru, 100);
        t1.play();
        t2.play();
        tie.add(t1);
        tie.add(t2);
        check("Playlist mostPlayed returns first on tie",
                tie.mostPlayed() == t1);

        // Boundary cases
        Artist a1900 = new Artist("Old", "jazz", 1900);
        Artist a2026 = new Artist("New", "pop", 2026);
        check("Artist debutYear boundaries 1900 and 2026",
                a1900.getDebutYear() == 1900
                && a2026.getDebutYear() == 2026
                && a1900.isActiveIn(1900)
                && !a1900.isActiveIn(1899));

        Song minSong = new Song("Min", aru, 1);
        Song maxSong = new Song("Max", aru, 3600);
        check("Song seconds boundaries 1 and 3600",
                minSong.getSeconds() == 1
                && maxSong.getSeconds() == 3600
                && minSong.duration().equals("0:01"));

        minSong.play();
        boolean firstLike = minSong.like();
        boolean secondLike = minSong.like();
        check("Song like limit at most one per play",
                firstLike && !secondLike && minSong.getLikes() == 1);

        Playlist lowCap = new Playlist("Low", 0);
        Playlist highCap = new Playlist("High", 150);
        lowCap.add(minSong);
        check("Playlist capacity clamp and full check",
                lowCap.getCapacity() == 1
                && highCap.getCapacity() == 100
                && !lowCap.add(maxSong));

        check("Playlist moveUp boundary indexes",
                !p.moveUp(0) && !p.moveUp(p.getCount()));

        // Invalid cases
        Artist badArtist = new Artist("   ", null, 1899);
        Artist badYearHigh = new Artist(null, "", 2027);
        check("Artist invalid inputs become defaults",
                badArtist.getName().equals("Unknown artist")
                && badArtist.getGenre().equals("other")
                && badArtist.getDebutYear() == 0
                && !badArtist.isActiveIn(2025)
                && badArtist.toString().equals("Unknown artist (other)")
                && badYearHigh.getDebutYear() == 0);

        Song badSong = new Song("", null, 0);
        Song tooLong = new Song("Long", aru, 3601);
        check("Song invalid inputs become defaults",
                badSong.getTitle().equals("Untitled")
                && badSong.getArtist().getName().equals("Unknown artist")
                && badSong.getSeconds() == 0
                && badSong.duration().equals("-:--")
                && badSong.likeRate() == 0.0
                && !badSong.like()
                && tooLong.getSeconds() == 0);

        Playlist badName = new Playlist("   ", 5);
        check("Playlist invalid name null duplicate and indexes",
                badName.getName().equals("New playlist")
                && !p.add(null)
                && !p.add(s1)
                && p.get(-1) == null
                && p.remove(99) == null
                && badName.mostPlayed() == null);

        // Defensive copy check
        Song[] copy = p.getSongs();
        int copyLen = copy.length;
        copy[0] = null;
        check("Playlist getSongs returns defensive copy",
                copyLen == 1 && p.get(0) == s1);

        System.out.println("Passed: " + passed + ", Failed: " + failed);
    }
}