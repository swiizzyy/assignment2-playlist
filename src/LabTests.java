public class LabTests {
    private static int passed;
    private static int failed;

    private static void check(String name, boolean condition) {
        if (condition) {
            passed++;
            System.out.println("PASS " + name);
        } else {
            failed++;
            System.out.println("FAIL " + name);
        }
    }

    public static void main(String[] args) {
        Artist artist = new Artist("Aru Nova", "pop", 2018);
        Song a = new Song("First", artist, 185);
        Song b = new Song("Second", artist, 60);
        Playlist list = new Playlist("Mix", 3);

        check("artist format", artist.toString().equals("Aru Nova (pop, since 2018)"));
        check("active from debut", artist.isActiveIn(2018) && !artist.isActiveIn(2017));
        check("duration", a.duration().equals("3:05"));
        check("add songs", list.add(a) && list.add(b) && list.getCount() == 2);
        check("duplicate rejected", !list.add(a));
        check("cannot like before play", !a.like());
        check("first wins tie", list.mostPlayed() == a);
        a.play();
        check("like once per play", a.like() && !a.like() && a.getLikes() == 1);
        check("like rate", a.likeRate() == 1.0 && b.likeRate() == 0.0);
        check("total seconds", list.totalSeconds() == 245);
        check("most played", list.mostPlayed() == a);
        check("move up", list.moveUp(1) && list.get(0) == b);
        check("remove shifts", list.remove(0) == b && list.get(0) == a && list.getCount() == 1);
        Song[] copy = list.getSongs();
        copy[0] = null;
        check("array copy", list.get(0) == a && copy.length == 1);

        Artist low = new Artist("A", "B", 1900);
        Artist high = new Artist("A", "B", 2026);
        check("year boundaries", low.getDebutYear() == 1900 && high.getDebutYear() == 2026);
        check("length boundaries", new Song("A", artist, 1).getSeconds() == 1
                && new Song("B", artist, 3600).duration().equals("60:00"));
        check("capacity boundaries", new Playlist("A", 0).getCapacity() == 1
                && new Playlist("B", 101).getCapacity() == 100);

        Artist unknown = new Artist(null, " ", 2027);
        Song invalid = new Song(" ", null, -1);
        check("invalid artist", unknown.getName().equals("Unknown artist")
                && unknown.getGenre().equals("other") && !unknown.isActiveIn(2026));
        check("invalid song", invalid.getTitle().equals("Untitled")
                && invalid.getArtist().getName().equals("Unknown artist")
                && invalid.duration().equals("-:--"));
        check("invalid indices", list.get(-1) == null && list.remove(9) == null && !list.moveUp(0));
        Playlist tiny = new Playlist(null, 1);
        check("null and full rejected", !tiny.add(null) && tiny.add(a) && !tiny.add(b));
        check("empty playlist", new Playlist("Empty", 1).mostPlayed() == null);
        tiny.playAll();
        check("shared song", tiny.get(0) == list.get(0) && list.get(0).getPlays() == 2);
        System.out.println("Passed: " + passed + ", Failed: " + failed);
    }
}
