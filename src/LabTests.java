public class LabTests {
    private static int passed = 0, failed = 0;

    private static void check(String name, boolean condition) {
        if (condition) {
            passed++;
            System.out.println("PASS " + name);
        } else {
            failed++;
            System.out.println("FAILED " + name);
        }
    }

    public static void main(String[] args) {
        normalCases();
        boundaryCases();
        invalidCases();
        copyCases();
        System.out.println();
        System.out.println("Passed| " + passed + ", Failed| " + failed);
    }

    private static void normalCases() {
        System.out.println("--- Normal ---");
        Artist artist = new Artist("Aru Nova", "pop", 2018);
        check("artist toString with a year", artist.toString().equals("Aru Nova (pop, since 2018)"));

        Song a = new Song("A", artist, 185);
        Song b = new Song("B", artist, 60);
        Song c = new Song("C", artist, 100);
        check("185 seconds is 3:05", a.duration().equals("3:05"));

        Playlist p = new Playlist("P", 5);
        Playlist other = new Playlist("Other", 5);
        p.add(a);
        p.add(b);
        p.add(c);
        other.add(a);
        check("totalSeconds is the sum", p.totalSeconds() == 345);

        p.playAll();
        other.playAll();
        check("shared song has the same plays in both playlists",
                p.get(0).getPlays() == 2 && other.get(0).getPlays() == 2);
        check("mostPlayed finds the song with most plays", p.mostPlayed() == a);

        a.like();
        check("likeRate is a double: 1 / 2 = 0.5", a.likeRate() == 0.5);

        check("moveUp swaps two songs", p.moveUp(2) && p.get(1) == c && p.get(2) == b);
        check("remove returns the song and shifts the rest",
                p.remove(0) == a && p.getCount() == 2 && p.get(0) == c && p.get(1) == b
                        && p.get(2) == null);
    }

    private static void boundaryCases() {
        System.out.println("--- Boundary ---");
        check("debut years 1900 and 2026 are kept",
                new Artist("X", "pop", 1900).getDebutYear() == 1900
                        && new Artist("X", "pop", 2026).getDebutYear() == 2026);
        check("debut years 1899 and 2027 become 0",
                new Artist("X", "pop", 1899).getDebutYear() == 0
                        && new Artist("X", "pop", 2027).getDebutYear() == 0);
        check("artist is active in the debut year itself",
                new Artist("X", "pop", 2018).isActiveIn(2018));
        check("lengths 1 and 3600 are kept",
                new Song("S", null, 1).getSeconds() == 1
                        && new Song("S", null, 3600).getSeconds() == 3600);
        check("lengths 0 and 3601 become 0",
                new Song("S", null, 0).getSeconds() == 0
                        && new Song("S", null, 3601).getSeconds() == 0);
        check("capacity 0 becomes 1, 101 becomes 100",
                new Playlist("P", 0).getCapacity() == 1
                        && new Playlist("P", 101).getCapacity() == 100);

        Playlist full = new Playlist("Full", 1);
        full.add(new Song("S", null, 10));
        check("add to a full playlist is false",
                !full.add(new Song("T", null, 10)) && full.getCount() == 1);

        Playlist tie = new Playlist("Tie", 2);
        Song first = new Song("First", null, 10);
        tie.add(first);
        tie.add(new Song("Second", null, 10));
        check("mostPlayed takes the first song on a tie", tie.mostPlayed() == first);
        check("moveUp(0) and moveUp(count) are false",
                !tie.moveUp(0) && !tie.moveUp(2) && tie.get(0) == first);
    }

    private static void invalidCases() {
        System.out.println("--- Invalid ---");
        Artist bad = new Artist(null, "  ", -1);
        check("invalid artist becomes unknown", bad.toString().equals("Unknown artist (other)"));
        check("unknown debut year is never active", !bad.isActiveIn(2020));

        Song song = new Song("", null, -5);
        check("invalid song becomes unknown",
                song.getTitle().equals("Untitled")
                        && song.getArtist().getName().equals("Unknown artist")
                        && song.duration().equals("-:--"));
        check("like without a play is false",
                !song.like() && song.getLikes() == 0 && song.likeRate() == 0.0);

        Playlist p = new Playlist(" ", 3);
        check("blank playlist name becomes New playlist", p.getName().equals("New playlist"));
        check("mostPlayed of an empty playlist is null", p.mostPlayed() == null);
        check("add(null) is false", !p.add(null) && p.getCount() == 0);
        p.add(song);
        check("the same object cannot be added twice", !p.add(song) && p.getCount() == 1);
        check("get and remove with a bad index are null",
                p.get(-1) == null && p.get(1) == null
                        && p.remove(-1) == null && p.remove(1) == null && p.getCount() == 1);
    }

    private static void copyCases() {
        System.out.println("--- Copy ---");
        Playlist p = new Playlist("P", 5);
        Song song = new Song("S", null, 10);
        p.add(song);
        Song[] copy = p.getSongs();
        check("getSongs has length count and the same objects", copy.length == 1 && copy[0] == song);
        copy[0] = null;
        check("changing the copy does not change the playlist", p.get(0) == song);
    }
}
