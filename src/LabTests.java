public class LabTests {

    private static int passed = 0;
    private static int failed = 0;

    private static void check(String name, boolean condition) {
        if (condition) {
            passed++;
            System.out.println("PASS: " + name);
        } else {
            failed++;
            System.out.println("FAIL: " + name);
        }
    }

    public static void main(String[] args) {

        Artist a = new Artist("Eve", "J-Pop", 2009);
        Song s1 = new Song("Song 1", a, 185);
        Song s2 = new Song("Song 2", a, 120);

        // Normal cases
        check("Artist name", a.getName().equals("Eve"));
        check("Active artist", a.isActiveIn(2026));
        check("Song duration", s1.duration().equals("3:05"));

        s1.play();
        s1.like();

        check("Play count", s1.getPlays() == 1);
        check("Like rate", s1.likeRate() == 1.0);

        // Boundary cases
        check("Minimum debut year",
                new Artist("A", "Pop", 1900).getDebutYear() == 1900);

        check("Maximum debut year",
                new Artist("A", "Pop", 2026).getDebutYear() == 2026);

        check("Minimum capacity",
                new Playlist("P", 0).getCapacity() == 1);

        check("Maximum capacity",
                new Playlist("P", 101).getCapacity() == 100);

        check("Maximum duration",
                new Song("S", a, 3600).getSeconds() == 3600);

        // Invalid cases
        Artist invalid = new Artist(null, "", 1800);

        check("Invalid artist name",
                invalid.getName().equals("Unknown artist"));

        check("Invalid debut year", invalid.getDebutYear() == 0);

        check("Invalid song duration",
                new Song("S", a, -5).getSeconds() == 0);

        check("Extra like rejected", !s1.like());

        // Playlist tests
        Playlist p = new Playlist("Test", 2);

        check("Add song", p.add(s1));
        check("Reject duplicate", !p.add(s1));
        check("Reject null", !p.add(null));
        check("Add second song", p.add(s2));

        check("Reject when full",
                !p.add(new Song("Song 3", a, 100)));

        check("Total seconds", p.totalSeconds() == 305);
        check("Most played", p.mostPlayed() == s1);

        check("Move song up", p.moveUp(1) && p.get(0) == s2);

        // Copy test
        Song[] copy = p.getSongs();
        copy[0] = null;

        check("Array copy protection", p.get(0) == s2);

        // Remove tests
        check("Remove song", p.remove(0) == s2);
        check("Shift after removal", p.get(0) == s1);
        check("Invalid index", p.get(-1) == null);

        System.out.println("\n=== Test Results ===");
        System.out.println("Passed: " + passed);
        System.out.println("Failed: " + failed);
    }
}
