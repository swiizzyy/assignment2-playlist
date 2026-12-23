public class Main {
    public static void main(String[] args) {
        Artist aru = new Artist("Aru Nova", "pop", 2018);
        Artist mira = new Artist("Mira Vale", "jazz", 2020);
        Artist unknown = new Artist(null, " ", 1800);

        Song first = new Song("City Lights", aru, 185);
        Song second = new Song("Tutut", aru, 212);
        Song third = new Song("Blue Morning", mira, 243);
        Song fourth = new Song("Night Walk", mira, 198);
        Song invalid = new Song(" ", null, -10);

        System.out.println("Invalid artist: " + unknown);
        System.out.println("Invalid song: " + invalid);

        Playlist morning = new Playlist("Morning", 5);
        Playlist evening = new Playlist("Evening", 4);
        morning.add(first);
        morning.add(second);
        morning.add(third);
        evening.add(fourth);
        evening.add(first);

        morning.playAll();
        morning.playAll();
        evening.playAll();
        first.like();
        first.like();
        second.like();
        third.like();
        morning.moveUp(1);
        Song removed = morning.remove(2);
        System.out.println("Removed: " + removed.getTitle());
        System.out.println("Most played: " + morning.mostPlayed().getTitle());

        System.out.println("\nPlaylist reports");
        morning.printReport();
        evening.printReport();
        System.out.println("Shared object: " + (morning.get(1) == evening.get(1)));
        System.out.println("Shared plays: " + morning.get(1).getPlays() + " / " + evening.get(1).getPlays());

        Song[] copy = morning.getSongs();
        copy[0] = null;
        System.out.println("Changing copy leaves playlist intact: " + (morning.get(0) == second));
    }
}
