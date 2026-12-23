public class Main {

    public static void main(String[] args) {

        Artist a1 = new Artist("Eve", "J-Pop", 2009);
        Artist a2 = new Artist("Ado", "J-Pop", 2017);

        Song s1 = new Song("Dramaturgy", a1, 235);
        Song s2 = new Song("Underdog", a1, 210);
        Song s3 = new Song("Show", a2, 208);
        Song s4 = new Song("Daulet", a2, 180);

        // Invalid objects
        Artist invalidArtist = new Artist("", null, 1800);
        Song invalidSong = new Song(null, null, -10);

        System.out.println("=== Invalid objects ===");
        System.out.println(invalidArtist);
        System.out.println(invalidSong);

        // Create playlists
        Playlist p1 = new Playlist("Favorites", 10);
        Playlist p2 = new Playlist("Daily Music", 5);

        p1.add(s1);
        p1.add(s2);
        p1.add(s3);
        p1.add(s4);

        p2.add(s1);
        p2.add(s3);

        // Play songs
        p1.playAll();
        p1.playAll();
        p2.playAll();

        // Likes
        s1.like();
        s1.like();
        s2.like();
        s3.like();

        System.out.println("\n=== Playlist reports ===");
        p1.printReport();
        System.out.println();
        p2.printReport();

        // Shared song
        System.out.println("\n=== Shared song ===");
        System.out.println("Plays in playlist 1: "
                + p1.get(0).getPlays());

        System.out.println("Plays in playlist 2: "
                + p2.get(0).getPlays());

        System.out.println("Same object: "
                + (p1.get(0) == p2.get(0)));

        // Move and remove
        System.out.println("\n=== Move and remove ===");
        p1.moveUp(1);
        System.out.println("Removed: " + p1.remove(3));
        p1.printReport();

        // Most played song
        System.out.println("\n=== Most played ===");
        System.out.println(p1.mostPlayed());

        // Array copy
        System.out.println("\n=== Array copy test ===");
        Song[] copy = p1.getSongs();
        copy[0] = null;

        System.out.println("Copy first element: " + copy[0]);
        System.out.println("Original first element: " + p1.get(0));
    }
}
